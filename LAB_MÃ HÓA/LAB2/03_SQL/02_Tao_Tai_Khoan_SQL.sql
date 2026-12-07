-- Sau khi quản trị viên tạo login lab2_user trong SSMS, ánh xạ user trong LAB 2.
USE [LAB2_MaHoaHienDai];
GO

IF DB_NAME() <> N'LAB2_MaHoaHienDai'
    THROW 50000, N'Chưa ở trong cơ sở dữ liệu LAB 2.', 1;
IF SUSER_ID(N'lab2_user') IS NULL
    THROW 50001, N'Cần quản trị viên tạo login lab2_user trước.', 1;

IF DATABASE_PRINCIPAL_ID(N'lab2_user') IS NULL
    CREATE USER [lab2_user] FOR LOGIN [lab2_user];

GRANT SELECT, INSERT ON dbo.app_users TO [lab2_user];
GRANT SELECT, INSERT ON dbo.crypto_history TO [lab2_user];
GO
