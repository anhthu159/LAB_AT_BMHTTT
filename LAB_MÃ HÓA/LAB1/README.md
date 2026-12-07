# LAB 1 – Mã hóa đối xứng cổ điển

Ứng dụng Java Swing gồm sáu thuật toán cổ điển, form tổng hợp, lịch sử SQL Server, ba phép phân tích mật mã và menu LAB 1.

## Build và chạy

Cần JDK 17 và Maven. Mở thư mục `LAB1_TuLam` trong NetBeans nếu cần chỉnh giao diện bằng GUI Builder.

Chạy các lệnh sau từ thư mục LAB1:

```powershell
mvn -f '.\LAB1_TuLam\pom.xml' clean package
java -jar '.\LAB1_TuLam\target\LAB1_TuLam-1.0-SNAPSHOT.jar'
```

JAR mở `frm_Menu`. Để thử kết nối SQL, chạy dự án Maven trong NetBeans hoặc thêm driver Microsoft JDBC vào classpath khi chạy Java. Nhập thông tin kết nối trực tiếp trên form.

## SQL Server

Chạy `03_SQL_SERVER/01_Tao_CSDL.sql` trong SSMS để tạo `LAB1_MaHoaCoDien` và `dbo.history`. Tập lệnh `03_Kiem_Tra_Du_Lieu.sql` đọc lịch sử từ đúng cơ sở dữ liệu LAB1.

SSMS đã xác minh schema. Luồng ghi và đọc qua JDBC còn **BLOCKED** vì TCP/IP của SQLEXPRESS đang tắt và instance chỉ nhận Windows Authentication. Các kết quả đã kiểm thử có trong [TIEN_DO_LAB1.md](TIEN_DO_LAB1.md).

## Tệp nộp

- [Mã nguồn Maven, Java và NetBeans Form](LAB1_TuLam)
- [Tập lệnh SQL Server](03_SQL_SERVER)
- [Báo cáo Word](Bao_Cao_LAB1_Nop.docx)
- [Ảnh minh chứng](04_HINH_ANH)

`LAB1_Nop.zip` chứa một bản của các tệp nộp, README và bảng tiến độ.
