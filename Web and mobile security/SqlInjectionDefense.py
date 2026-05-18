import sqlite3
import psycopg2
 
# ❌ Конкатенация строк - классика жанра
def find_user_bad(username: str):
	conn = sqlite3.connect('app.db')
	# username = "admin' --" → SELECT * FROM users WHERE name = 'admin' --'
	# Результат: вход без пароля
	query = f"SELECT * FROM users WHERE username = '{username}'"
	return conn.execute(query).fetchone()
 
# ✅ Параметризованные запросы
def find_user_good(username: str):
	conn = sqlite3.connect('app.db')
	return conn.execute(
    	"SELECT * FROM users WHERE username = ?",
    	(username,)   # библиотека сама экранирует
	).fetchone()
 
# ✅ ORM (SQLAlchemy) - еще надежнее
from sqlalchemy.orm import Session
from models import User
 
def find_user_orm(db: Session, username: str):
	return db.query(User).filter(User.username == username).first()
	# ORM всегда использует параметризацию
