use Symfony\Contracts\Cache\ItemInterface;
use Symfony\Contracts\Cache\CacheInterface;
use Symfony\Component\Lock\LockFactory;

final class ExternalServiceTokenProvider
{
    public function __construct(
        private CacheInterface $cache,
        private LockFactory $lockFactory,
        private ExternalAuthClient $authClient,
    ) {
    }

    public function getToken(): string
    {
        return $this->cache->get('external_service_jwt', function (ItemInterface $item): string {
            $lock = $this->lockFactory->createLock('external_service_jwt_refresh', 10);

            $lock->acquire(true);

            try {
                return $this->cache->get('external_service_jwt_locked', function (ItemInterface $lockedItem): string {
                    $token = $this->authClient->requestToken();

                    // TTL лучше ставить меньше реального времени жизни токена,
                    // чтобы не использовать токен на границе expiration.
                    $lockedItem->expiresAfter(240);

                    return $token;
                });
            } finally {
                $lock->release();
            }
        });
    }
}