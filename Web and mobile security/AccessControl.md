// ❌ НЕПРАВИЛЬНО: проверка роли только на фронтенде
function showAdminSection() {
	const user = JSON.parse(localStorage.getItem('currentUser'));
	if (user && user.role === 'admin') {
    		renderAdminPanel(); // Можно скрыть UI, но запрос на сервер все равно пройдет
	}
}
 
// Злоумышленник просто вызовет напрямую:
// fetch('/api/admin/users').then(r => r.json()).then(console.log)
// - если сервер не проверяет права, данные придут
 
// ✅ ПРАВИЛЬНО: сервер всегда проверяет токен
// Python/FastAPI пример серверной проверки:
//
// @app.get("/api/admin/users")
// async def get_admin_users(current_user: User = Depends(get_current_user)):
// 	if current_user.role != "admin":
//     		raise HTTPException(status_code=403, detail="Forbidden")
// 	return await db.get_all_users()