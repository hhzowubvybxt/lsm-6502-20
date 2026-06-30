USE longmao;

-- Insert default test user
-- Username: admin
-- Password: 123456 (stored as plain text for demo purposes)
INSERT INTO users (username, password) VALUES ('admin', '123456')
ON DUPLICATE KEY UPDATE username = username;
