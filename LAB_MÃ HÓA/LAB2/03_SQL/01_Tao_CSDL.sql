-- Chạy bằng quyền hiện có trong SSMS. Tạo đúng cơ sở dữ liệu của LAB 2.
IF DB_ID(N'LAB2_MaHoaHienDai') IS NULL
    CREATE DATABASE [LAB2_MaHoaHienDai];
GO

USE [LAB2_MaHoaHienDai];
GO

-- Kiểm tra ngữ cảnh cả khi lệnh USE thất bại trong SSMS.
IF DB_NAME() <> N'LAB2_MaHoaHienDai'
    THROW 50000, N'Chưa ở trong cơ sở dữ liệu LAB 2.', 1;

IF OBJECT_ID(N'dbo.app_users', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.app_users (
        user_id INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
        username NVARCHAR(40) NOT NULL UNIQUE,
        salt VARBINARY(16) NOT NULL,
        password_hash VARBINARY(32) NOT NULL,
        created_at DATETIME2(0) NOT NULL DEFAULT SYSUTCDATETIME()
    );
END;

IF OBJECT_ID(N'dbo.crypto_history', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.crypto_history (
        history_id BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
        algorithm NVARCHAR(40) NOT NULL,
        operation NVARCHAR(16) NOT NULL,
        app_username NVARCHAR(40) NULL,
        input_length INT NOT NULL,
        output_length INT NOT NULL,
        created_at DATETIME2(0) NOT NULL DEFAULT SYSUTCDATETIME()
    );
END;

SELECT name FROM sys.tables WHERE name IN (N'app_users', N'crypto_history') ORDER BY name;
GO
