# Thực hành hạ tầng DNS LAB8 trên VMware

Đọc `TIEN_DO_LAB8.md` để biết phần đã xác minh và phần còn BLOCKED. Bộ gốc dùng tên `LAB9_Resources` và miền `lab9.test`. Báo cáo giữ tên LAB8 theo lớp học.

## 1. Mạng ảo và vai trò

Trong VMware Workstation Pro, mở **VM Settings → Network Adapter → LAN Segments** và dùng segment `DNS-LAB`. Chỉ gắn card của các VM có vai trò đã xác định. Card DNS-LAB của pfSense dùng IPv4 `10.9.0.1/24`, không đặt upstream gateway hoặc DHCP. Gán theo MAC của card mới để tránh nhầm với card đang phục vụ MGMT, DMZ hoặc LAN-DOMAIN. Kiểm tra các guest làm bài chỉ còn kết nối DNS-LAB hoạt động trong pha đo.

| Vai trò | IP | DNS |
| --- | --- | --- |
| pfSense DNSLAB | `10.9.0.1/24` | Theo cấu hình quản trị hiện có |
| Ubuntu DNS-SERVER | `10.9.0.10/24` | `127.0.0.1` khi BIND đang chạy |
| Victim | `10.9.0.100/24` | `10.9.0.10` |
| Kali | `10.9.0.200/24` | `10.9.0.10` |
| APP-TEST, nếu có | `172.16.6.20` | Authoritative cho `external.lab9.test` |
| DMZ-WEB, nếu có | `172.16.6.10` | Đích A của `www.lab9.test` |

Tạo các rule trong **Firewall → Rules → DNSLAB** theo ma trận `cau-hinh/pfsense/dnslab-rules.csv`. Bật ngoại lệ DNS và HTTP riêng khi đích tương ứng đã xác nhận. Xem thêm các rule floating có thể chạy trước rule trên interface. Lưu log block rồi quan sát mục **Status → System Logs → Firewall** trên pfSense. Truy vấn ở cùng LAN Segment không đi qua pfSense và phải được kiểm soát bằng chính sách mạng của guest nếu cần. Giữ nguyên các state dùng chung của firewall.

## 2. BIND9 và IP tĩnh

Chuẩn bị `bind9`, `dnsutils`, `tcpdump` từ kho chính thức trên Ubuntu bằng kết nối cài đặt đã được phép. Dùng `ip -br link` và MAC VMware để thay `DNSLAB_IF` trong từng mẫu Netplan bằng interface đúng. Sao lưu tệp đang dùng, đối chiếu cấu hình có sẵn của interface, cài YAML với quyền `0600`, rồi chạy `sudo netplan generate` và `sudo netplan try` từ console. Khi xác nhận route đúng, chạy `sudo netplan apply`. Trên Kali, cấu hình profile NetworkManager của card DNS-LAB với IP `10.9.0.200/24`, gateway `10.9.0.1` và DNS `10.9.0.10`.

Sao lưu cấu hình BIND cũ trước khi áp dụng. Các tệp mẫu dùng ACL DNS-LAB, chặn zone transfer, bật DNSSEC validation và DNS COOKIE. Đặt các tệp vào `/etc/bind` sau khi đối chiếu nội dung chỉ phục vụ LAB8. Bật dòng `include` cho `forward-app-test.conf` sau khi APP-TEST phục vụ `www.external.lab9.test` và pfSense cho phép DNS từ `10.9.0.10` đến APP-TEST.

```sh
sudo named-checkconf -z
sudo named-checkzone lab9.test /etc/bind/db.lab9.test
sudo named-checkzone 0.9.10.in-addr.arpa /etc/bind/db.10.9.0
sudo systemctl restart named
sudo ss -luntp '( sport = :53 )'
```

## 3. Baseline và capture DNS hợp lệ

Trên Victim chạy `ip -br addr`, `ip route` và `resolvectl status`. Sau đó đối chiếu cùng kết quả DNS từ các công cụ sau.

```sh
dig @10.9.0.10 www.lab9.test A
dig @10.9.0.10 -x 10.9.0.100
dig @10.9.0.10 www.lab9.test A +tcp
nslookup www.lab9.test 10.9.0.10
resolvectl query www.lab9.test
python3 source/kiem_tra_dns.py
```

Khi APP-TEST sẵn sàng, chạy thêm `python3 source/kiem_tra_dns.py --app-test` và hỏi `www.external.lab9.test` hai lần. So sánh TTL, cờ `aa`/`ra` và số truy vấn BIND gửi tới APP-TEST. TTL giảm và lần sau không có truy vấn upstream là bằng chứng cache nếu hai lượt được đo trong cùng TTL. Trên Victim hoặc DNS-SERVER, mở capture đúng card và dùng bộ lọc trong `cau-hinh/wireshark/filters.txt`. Đối chiếu query và response theo Transaction ID, tên, loại bản ghi, IP và cặp cổng. Chỉ thấy broadcast trên Kali là điều có thể xảy ra vì lưu lượng unicast không gửi đến máy này.

Chạy `dig @10.9.0.10 www.lab9.test A +cookie` và kiểm tra dòng `COOKIE` trong phần OPT. `+dnssec` yêu cầu dữ liệu DNSSEC. Để chứng minh xác thực, cần một zone có ký và chuỗi tin cậy hoặc trust anchor trong lab. Zone `lab9.test` hiện là zone unsigned. Kiểm tra chặn DNS đi qua pfSense bằng TCP và UDP tới đích thử nghiệm đã xác nhận, sau đó đối chiếu firewall log. Giữ truy vấn trong mạng ảo.

## 4. Task 1 và khôi phục

Trên Victim, lưu một bản sao riêng của `/etc/hosts` giữ quyền và chủ sở hữu. Xác nhận `getent ahostsv4 www.lab9.test` và `dig @10.9.0.10 www.lab9.test +short` cùng trả `172.16.6.10`. Thêm tạm `10.9.0.200 www.lab9.test` vào `/etc/hosts` nếu file chưa chứa tên này. Ghi kết quả `getent` và `dig` trong cùng ảnh. Dùng HTTP chỉ khi có dịch vụ web thử nghiệm đã xác nhận. Khôi phục bản sao, chạy `cmp` so nội dung, `sudo resolvectl flush-caches` nếu dịch vụ đang hoạt động, rồi lặp `getent` và `dig`. Task 2 và Task 3 có trạng thái BLOCKED.

## 5. Thành phần hồ sơ

| Đường dẫn | Nội dung |
| --- | --- |
| Báo cáo Word ở thư mục gốc của `NOP_BAI` | Báo cáo sinh viên và ảnh thực tế |
| `TIEN_DO_LAB8.md` | Trạng thái, bằng chứng và hạng mục còn thiếu |
| `anh/` | Ảnh thật chụp trong VMware Workstation |
| `cau-hinh/bind9/` | ACL, DNSSEC, DNS COOKIE, hai zone và forward tùy chọn |
| `cau-hinh/netplan/` | Mẫu IP tĩnh cho DNS-SERVER và Victim Ubuntu |
| `cau-hinh/pfsense/` | Ma trận rule dành riêng cho DNSLAB |
| `cau-hinh/wireshark/` | Bộ lọc bắt và đọc DNS hợp lệ |
| `source/kiem_tra_dns.py` | Kiểm tra bản ghi A/PTR qua UDP, TCP và forward tùy chọn |

Nguồn đối chiếu gồm tài liệu Word LAB8, bộ tài nguyên gốc và [BIND 9 Administrator Reference Manual](https://bind9.readthedocs.io/en/stable/reference.html).
