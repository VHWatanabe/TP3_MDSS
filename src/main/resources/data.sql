INSERT INTO books (title, author, price)
VALUES ('Título Teste', 'Victor Watanabe', 120.00)
ON CONFLICT DO NOTHING;