USE [LAB1_MaHoaCoDien];
GO

IF DB_NAME() <> N'LAB1_MaHoaCoDien'
    THROW 50000, N'Sai cơ sở dữ liệu. Hủy thao tác.', 1;

SELECT TOP (20) id, created_at, algorithm, operation, input_text, result_text
FROM dbo.history
ORDER BY id DESC;

SELECT COUNT_BIG(*) AS so_ban_ghi FROM dbo.history;

SELECT algorithm, COUNT_BIG(*) AS so_lan
FROM dbo.history
GROUP BY algorithm
ORDER BY so_lan DESC, algorithm;
GO
