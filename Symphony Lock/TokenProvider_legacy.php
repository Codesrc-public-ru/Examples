public function getToken(): string
{
    $item = $this->cache->getItem('external_service_jwt');

    if ($item->isHit()) {
        return $item->get();
    }

    $token = $this->authClient->requestToken();

    $item->set($token);
    $item->expiresAfter(300);

    $this->cache->save($item);

    return $token;
}