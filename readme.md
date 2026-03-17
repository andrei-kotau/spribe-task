     * -- Other --
     * Authentication (try to get 403 for some endpoints)
     *
     * - Плохие респонс коды в апи-сообщениях
     * - player/get/all не возвращает role
     * - as tests can run in prod, it is good to cleanup all users created during the test
     * - I don't see any restrictions in requirements so in my tests Admin can
     * Delete Self, but not sure whether this is expected behavior