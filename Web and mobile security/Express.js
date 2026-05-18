const express = require('express');
const helmet = require('helmet');
const app = express();
 
// helmet настраивает ключевые заголовки одной строкой
app.use(helmet({
	contentSecurityPolicy: {
    	directives: {
        	defaultSrc: ["'self'"],
        	scriptSrc: ["'self'", "https://cdn.trusted.com"],
        	styleSrc: ["'self'", "'unsafe-inline'"],  // осторожно с unsafe-inline!
        	imgSrc: ["'self'", "data:", "https:"],
        	connectSrc: ["'self'", "https://api.myservice.com"],
        	fontSrc: ["'self'", "https://fonts.gstatic.com"],
        	objectSrc: ["'none'"],          	// запрет Flash и плагинов
        	frameAncestors: ["'none'"],     	// X-Frame-Options: DENY
        	upgradeInsecureRequests: [],    	// HTTP → HTTPS автоматически
    	}
	},
	hsts: {
    	maxAge: 31536000,       	// HTTPS на 1 год
    	includeSubDomains: true,
    	preload: true           	// для включения в браузерный preload list
	},
	noSniff: true,              	// X-Content-Type-Options: nosniff
	referrerPolicy: { policy: 'strict-origin-when-cross-origin' }
	// Примечание: xssFilter (X-XSS-Protection) удален начиная с helmet v7 -
	// заголовок депрекирован и не поддерживается современными браузерами.
	// Защиту от XSS обеспечивает CSP выше.
}));
 
// Rate limiting - критично для /login, /register, /api/*
const rateLimit = require('express-rate-limit');
const loginLimiter = rateLimit({
	windowMs: 15 * 60 * 1000,  // 15 минут
	max: 5,                 	// максимум 5 попыток входа
	message: 'Слишком много попыток, попробуйте позже',
	standardHeaders: true,
	legacyHeaders: false
});
app.post('/login', loginLimiter, authController.login);
