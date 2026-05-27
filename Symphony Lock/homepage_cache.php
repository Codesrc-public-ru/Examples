$value = $cache->get('homepage_data', function (ItemInterface $item) {
    $item->expiresAfter(3600);

    return $repository->findHomepageData();
});