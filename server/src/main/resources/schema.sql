-- 创建用户表
CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 插入一条测试数据
INSERT INTO users (username, password, email) 
VALUES ('admin', '123456', 'admin@example.com')
ON CONFLICT (username) DO NOTHING;
