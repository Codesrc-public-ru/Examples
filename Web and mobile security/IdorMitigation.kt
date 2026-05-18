// Android - уязвимый запрос (Kotlin)
// ❌ Злоумышленник может подменить userId через перехват трафика
fun loadUserProfile(userId: String) {
	apiService.getUserProfile(userId) // GET /api/users/456 вместо /api/users/123
}
 
// ✅ Правильный паттерн: ID берется из JWT на сервере
fun loadMyProfile() {
	apiService.getMyProfile() // GET /api/users/me
	// Сервер извлечет userId из Authorization: Bearer <token>
}
