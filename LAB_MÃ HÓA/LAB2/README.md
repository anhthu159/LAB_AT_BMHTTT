Nguyễn Thị Anh Thư_1150080159
# LAB 2 — Mã hóa đối xứng hiện đại

Project Maven `LAB2_MaHoaHienDai` dùng JDK 17, package `week_02` và mở chương trình từ `frm_Menu`. Tệp `.form` đặt cạnh tệp `.java` để mở bằng NetBeans Design. Mã Python nằm trong `LAB2_Python`. Xem [tiến độ kiểm thử](TIEN_DO_LAB2.md) để biết kết quả đã xác nhận trên máy thực hành.

## Java

1. Trong NetBeans, dùng **File → Open Project** và chọn thư mục `LAB2_MaHoaHienDai` có `pom.xml`.
2. Dùng **Clean and Build**, sau đó **Run Project** (F6). Muốn chạy riêng một form, mở tệp `.java` tương ứng và dùng **Run File** (Shift+F6).
3. Chọn bài từ menu. Với Twofish và AES-CTR, tạo IV hoặc nonce mới khi mã hóa và giữ nguyên giá trị tương ứng để giải mã.

Có thể build và chạy bằng PowerShell từ thư mục LAB2. Các đường dẫn dưới đây dùng Maven cache mặc định và đúng phiên bản trong PDF.

```powershell
$env:JAVA_HOME = (Get-Command javac.exe).Source | Split-Path -Parent | Split-Path -Parent
mvn -f LAB2_MaHoaHienDai/pom.xml clean package
$bc = Join-Path $env:USERPROFILE '.m2/repository/org/bouncycastle/bcprov-jdk18on/1.78.1/bcprov-jdk18on-1.78.1.jar'
$jdbc = Join-Path $env:USERPROFILE '.m2/repository/com/microsoft/sqlserver/mssql-jdbc/12.8.1.jre11/mssql-jdbc-12.8.1.jre11.jar'
$cp = "LAB2_MaHoaHienDai/target/classes;$bc;$jdbc"
java -cp $cp week_02.frm_Menu
```

Chạy các ca kiểm thử độc lập đã biên dịch trong `src/test/java`:

```powershell
java '-Dfile.encoding=UTF-8' -cp "LAB2_MaHoaHienDai/target/test-classes;$cp" week_02.Lab2Checks
```

## Python

Cần Python 3.10 trở lên có Tkinter và thư viện `cryptography`. Chỉ cài thư viện nếu môi trường đang dùng còn thiếu. Có thể cho Python đi kèm Codex dùng `TCL_LIBRARY` và `TK_LIBRARY` trỏ vào thư mục Tcl/Tk khả dụng trên máy.

```powershell
cd LAB2_Python
py -c "import cryptography; import tkinter; print(tkinter.Tcl().eval('info patchlevel'))"
py aes_cbc_gui.py --self-test
py aes_cbc_gui.py
```

Nếu thiếu thư viện mã hóa, chạy `py -m pip install cryptography` một lần trong môi trường Python sẽ dùng.

## SQL Server

1. Trong SSMS có thể dùng Windows Authentication qua shared memory với `lpc:.\SQLEXPRESS` để xem riêng `LAB2_MaHoaHienDai`. Hai bảng của bài đã được tạo. `03_SQL/01_Tao_CSDL.sql` dùng khi chuẩn bị trên máy khác.
2. Phần JDBC theo PDF đang BLOCKED vì instance dùng chung, TCP/IP tắt và chỉ dùng Windows Authentication. Chỉ thực hiện các bước dưới đây trong cửa sổ bảo trì đã được duyệt.
3. Sau khi có kết nối loopback và login riêng, nhập thông tin SQL ở form **Kết nối SQL Server**. Mở **AES + Login**, đăng ký tài khoản ứng dụng mới, đăng nhập để nhận Ticket 32 ký tự HEX rồi thử Encrypt/Decrypt. Dùng **Xem lịch sử** và `03_SQL/03_Kiem_Tra_Du_Lieu.sql` để đối chiếu. Mật khẩu ứng dụng được lưu ở dạng băm PBKDF2 có salt. Lịch sử ghi tên thuật toán, thao tác, người dùng và độ dài dữ liệu.

Các bài ngoài AES + Login có thể chạy khi SQL Server chưa kết nối. AES-GCM xác thực bản mã bằng tag. RC4, CTR và các bài CBC minh họa mã hóa trong phạm vi bài thực hành, nên thông báo lỗi giải mã ở các chế độ đó chỉ phản ánh ca dữ liệu đã thử.

### Đề xuất kiểm thử JDBC trong cửa sổ bảo trì

- Ghi lại cấu hình của riêng `SQLEXPRESS` trước khi đổi và kiểm tra cổng `14333` còn trống. Cấu hình đọc được trên máy thực hành có Windows Authentication only, TCP/IP tắt, `Listen All` đang bật. Mục `IP10` là `127.0.0.1`, đang disabled, Dynamic Ports bằng `0` và TCP Port trống. Kiểm tra lại mục loopback theo địa chỉ ngay trước khi dùng. Các mục IP khác và IPAll được giữ nguyên.
- Trong thời gian được duyệt, bật TCP/IP của `SQLEXPRESS`, đặt `Listen All = No`, bật riêng `127.0.0.1`, xóa giá trị Dynamic Ports của mục loopback và đặt TCP Port của mục đó là `14333`. Chọn Mixed Authentication để kiểm thử SQL login theo PDF. Khởi động lại riêng dịch vụ `SQLEXPRESS` một lần sau khi đặt cả hai thay đổi, rồi xác minh cổng chỉ lắng nghe trên `127.0.0.1`. [TCP/IP Properties](https://learn.microsoft.com/en-us/sql/tools/configuration-manager/tcp-ip-properties-ip-addresses-tab?view=sql-server-ver17) · [SQL Server authentication mode](https://learn.microsoft.com/en-us/sql/database-engine/configure-windows/change-server-authentication-mode?view=sql-server-ver17)
- Tạo SQL login tạm `lab2_user` nếu tên còn trống. Dùng mật khẩu ngẫu nhiên riêng và nhập trực tiếp ở form. Chạy `03_SQL/02_Tao_Tai_Khoan_SQL.sql` để ánh xạ user trong database LAB 2 và chỉ cấp `SELECT`/`INSERT` trên `dbo.app_users` và `dbo.crypto_history`. Kết nối bằng địa chỉ `127.0.0.1:14333` và database `LAB2_MaHoaHienDai`.
- Hai lần restart dự kiến, khi áp dụng và khi hoàn nguyên, đều ngắt phiên đang dùng `SQLEXPRESS`. Giao dịch chưa hoàn tất có thể bị rollback. Thực hiện ở thời điểm người phụ trách xác nhận ứng dụng dùng chung có thể ngắt kết nối.
- Sau kiểm thử, đóng phiên JDBC, thu hồi user và login tạm do lần kiểm thử tạo, khôi phục giá trị gốc của TCP/IP, `Listen All`, mục loopback và chế độ xác thực. Khởi động lại `SQLEXPRESS`, rồi xác minh trạng thái Windows Authentication only, cổng `14333` đã đóng và truy vấn Windows Authentication qua shared memory vào LAB 2 vẫn chạy.
