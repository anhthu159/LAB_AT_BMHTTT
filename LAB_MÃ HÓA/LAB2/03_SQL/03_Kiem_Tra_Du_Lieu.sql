USE [LAB2_MaHoaHienDai];
GO

IF DB_NAME() <> N'LAB2_MaHoaHienDai'
    THROW 50000, N'Chưa ở trong cơ sở dữ liệu LAB 2.', 1;

SELECT user_id, username, DATALENGTH(salt) AS salt_bytes,
       DATALENGTH(password_hash) AS hash_bytes, created_at
FROM dbo.app_users
ORDER BY user_id DESC;

SELECT TOP (100) history_id, created_at, algorithm, operation, app_username, input_length, output_length
FROM dbo.crypto_history
ORDER BY history_id DESC;
GO
