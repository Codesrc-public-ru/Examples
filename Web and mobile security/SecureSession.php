<?php
// ❌ Предсказуемый session ID, нет таймаута, нет HttpOnly
session_start();
$_SESSION['user_id'] = $user_id;
 
// ✅ Правильная настройка сессий
ini_set('session.cookie_httponly', 1); 	// защита от XSS
ini_set('session.cookie_secure', 1);   	// только HTTPS
ini_set('session.cookie_samesite', 'Strict'); // защита от CSRF
ini_set('session.gc_maxlifetime', 1800);   // 30 минут
 
session_start();
session_regenerate_id(true);           	// новый ID после логина
 
$_SESSION['user_id'] = $user_id;
$_SESSION['last_activity'] = time();
 
// Проверка таймаута при каждом запросе
function validateSession() {
	if (isset($_SESSION['last_activity']) &&
        (time() - $_SESSION['last_activity'] > 1800)) {
    	session_destroy();
    	header('Location: /login');
    	exit();
	}
	$_SESSION['last_activity'] = time();
}
