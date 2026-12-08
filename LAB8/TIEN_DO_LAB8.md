# Tiến độ LAB8 trên VMware Workstation

Cập nhật ngày 08/12/2026.

| Hạng mục | Trạng thái | Kết quả hiện tại |
| --- | --- | --- |
| Đọc hướng dẫn và ZIP | PASS | Đối chiếu tài liệu LAB8 và bộ tài nguyên có thư mục `LAB9_Resources`. Kiểm tra CRC của ZIP gốc và đối chiếu 18 mã SHA-256. Miền thực hành là `lab9.test`. |
| Kiểm kê VMware | PASS | Đã mở VMware Workstation, đối chiếu RAM, card mạng và dung lượng đĩa cấu hình, lưu ảnh ba VM ứng viên. |
| Xác định VM cho từng vai trò | BLOCKED | Console Ubuntu có cấu hình web `normal.lab7.test`. Giữ VM này cho LAB7. Chưa tìm thấy Ubuntu dành riêng cho DNS-SERVER hoặc một Victim riêng. Hai VM Kali có cùng tên hiển thị. |
| DNS-LAB và pfSense | BLOCKED | VMware chưa có LAN Segment `DNS-LAB`. pfSense đang tạm dừng, OPT2 đã gán DMZ `172.16.6.1/24`. Computer Use đã dừng trước khi tạo segment hoặc thêm card. |
| BIND9, Victim và Kali | BLOCKED | Đã chuẩn bị cấu hình mẫu và công cụ kiểm tra. Chưa áp dụng trên VM. |
| Baseline, bắt gói và kiểm tra phòng thủ | BLOCKED | Chưa có truy vấn thực nghiệm hoặc tệp bắt gói. |
| Task 1 và khôi phục `/etc/hosts` | BLOCKED | Chưa sửa file trên Victim. |
| Task 2 – Direct DNS spoofing | BLOCKED | Chưa kiểm thử, ngoài phạm vi thực hành. |
| Task 3 – DNS cache poisoning | BLOCKED | Chưa kiểm thử, ngoài phạm vi thực hành. |
| Báo cáo Word và hồ sơ | PASS | Chỉnh báo cáo sinh viên tại chỗ, giữ thông tin gốc và Times New Roman. Có ba ảnh VMware và đủ mười câu trả lời. |
| Kiểm tra hiển thị Word | BLOCKED | Kiểm tra được văn bản, font và ảnh trong DOCX. Phiên dòng lệnh hiện tại thiếu trình dựng trang Word. |
| Kiểm tra ZIP nộp bài | PASS | Đủ 16 tệp. Đã giải nén và đối chiếu SHA-256 từng tệp, không có tên hoặc nội dung trùng. |

VMware đang mở các VM ứng viên sau. Các số VMDK là tổng kích thước tệp đĩa trên ổ D, hệ số GiB.

| VM ứng viên | Trạng thái VMware | RAM | Đĩa ảo / VMDK | Card mạng quan sát được |
| --- | --- | ---: | ---: | --- |
| pfSense (`FreeBSD version 10 and earlier 64-bit`) | Tạm dừng | 2 GiB | 20 / 1,61 GiB | VMnet8, VMnet2, hai LAN Segment |
| `Ubuntu 64-bit` | Đã trả về tạm dừng sau kiểm kê | 4 GiB | 20 / 4,90 GiB | Hai LAN Segment, cả hai cũng gắn vào pfSense |
| Kali (`Debian 12.x 64-bit.vmx`) | Tắt | 2 GiB | 20 / 16,01 GiB | NAT, Host-only |
| `Kali Linux.vmx` | Có file VMX | 2 GiB | 20 / 15,87 GiB | Host-only |

Ổ D còn khoảng 14,77 GiB tại thời điểm kiểm kê. Chưa tạo VM hoặc snapshot. Sau khi người dùng xác nhận, đã tạm dừng Ubuntu LAB7 qua `vmrun`. Nhật ký VMware ghi trạng thái `suspended`. Computer Use đã dừng theo yêu cầu của người dùng. Bản `vmrun` trên máy không cung cấp lệnh tạo LAN Segment, còn thao tác trong hệ điều hành khách cần phiên quản trị của VM dành cho LAB8.

## Kết quả kiểm tra dự kiến

- `dig`, `nslookup` và `resolvectl` trả `172.16.6.10` cho `www.lab9.test`. PTR của `10.9.0.100` trả `victim.lab9.test.`.
- Phép thử `www.external.lab9.test` và cache phụ thuộc vào APP-TEST trong DMZ.
- Task 1 dự kiến làm `getent` trả `10.9.0.200` trong khi `dig @10.9.0.10` vẫn trả `172.16.6.10`. Khôi phục được xác nhận bằng `cmp`, sau đó chạy lại hai phép tra cứu.

## File đã chuẩn bị

- `NOP_BAI/anh/01-vmware-pfsense-kiem-ke.jpg`
- `NOP_BAI/anh/02-vmware-ubuntu-kiem-ke.jpg`
- `NOP_BAI/anh/03-vmware-kali-kiem-ke.jpg`
- `NOP_BAI/cau-hinh/bind9/` chứa cấu hình mẫu, zone thuận/nghịch và forward tùy chọn.
- `NOP_BAI/cau-hinh/netplan/` chứa mẫu địa chỉ DNS-SERVER và Victim.
- `NOP_BAI/cau-hinh/pfsense/dnslab-rules.csv` chứa ma trận rule DNSLAB.
- `NOP_BAI/cau-hinh/wireshark/filters.txt` chứa bộ lọc lưu lượng DNS hợp lệ.
- `NOP_BAI/source/kiem_tra_dns.py` kiểm tra bản ghi A, PTR và DNS qua TCP.
- `NOP_BAI/README.md` ghi quy trình dựng lại và vai trò các file.
- `NOP_BAI/LAB8_1150080159-Nguyễn Thị Anh Thư.docx` là bản báo cáo sinh viên đã chỉnh trực tiếp và chuyển vào thư mục nộp bài.
- `NOP_BAI.zip` chứa báo cáo, tiến độ, README, cấu hình, nguồn Python và ba ảnh minh chứng hiện có.
