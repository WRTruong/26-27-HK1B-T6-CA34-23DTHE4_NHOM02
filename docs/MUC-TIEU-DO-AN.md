# MỤC TIÊU ĐỒ ÁN — Hệ thống giám sát sức khỏe máy chủ (Agent – Monitor, TCP/UDP)

Nhóm 02, lớp 23DTHE4 · HP: Lập trình mạng máy tính · Java 22 (JDK 22.0.x) · Maven · Swing · SQL Server (JDBC)

> Tổng hợp từ 4 nguồn: phiếu đăng ký đề tài
> (`NOI-DUNG-PHIEU-DANG-KY-giam-sat-server.md`, bản in `NHOM02-DANGKYDETAICUOIKY.docx`),
> kế hoạch (`KE-HOACH-NGAY-VA-TUAN-4-THANH-VIEN.md`), phân công
> (`PHAN-CONG-4-THANH-VIEN.md`) và `CHECKLIST.md`.
> Số vai trò `TV1–TV4` không trùng số trong phiếu; đối chiếu bằng tên.

---

## 1. Mục tiêu cơ bản (mức tối thiểu để đạt)

Mức mà nếu thiếu một mục thì coi như chưa đạt đồ án:

1. **Đúng lập trình mạng:** dùng TCP cho bản tin chỉ số (đầy đủ, đúng thứ tự), UDP cho
   heartbeat, giao thức ứng dụng tự định nghĩa (JSON theo dòng: `agentId, cpu, ram,
   conn, ts`), bắt tay `HELLO <token>` (từ chối token sai), mô hình Client–Server
   (monitor chủ động kết nối nhiều agent).
2. **Đúng mô hình đa luồng:** mỗi agent 1 luồng/kết nối; một agent chết hoặc mất kết nối
   không ảnh hưởng các agent khác; đóng socket và giải phóng tài nguyên khi ngắt.
3. **Chạy thật trên 1 máy (theo `CHECKLIST.md` trước khi demo):**
   - tạo database bằng `db/schema.sql`, điền `config/db.properties`;
   - chạy 3 agent ở cổng 9001/9002/9003, monitor hiện đủ 3 dòng số liệu thật;
   - tắt 1 agent: dòng đó chuyển Offline, 2 agent còn lại vẫn chạy;
   - bảng `metrics` có bản ghi mới, timestamp khớp với dòng trên giao diện;
   - đổi vai trò agent/monitor chỉ bằng tham số dòng lệnh, cùng một file jar.
4. **Quy tắc repo (trước khi merge PR):** `mvn package` qua; commit chỉ trong thư mục
   mình phụ trách; không hard-code IP, cổng, tên máy, token, tài khoản DB; SQL dùng
   `PreparedStatement`; không thêm dependency ngoài `mssql-jdbc`; mỗi người đọc và giải
   thích được code mình commit; `main` chỉ nhận qua PR từ nhánh `feature/...` với 1 approve
   và do Trưởng merge (`docs/QUY-TAC-REPO-MOI.md`).
5. **Bộ hồ sơ nộp đúng hạn lớp (hết buổi 09):** báo cáo, slide, phiếu thuyết minh,
   video demo dự phòng (7 màn), source trên GitHub (nhánh `main`, tag `v1.0`).

## 2. Mục tiêu cuối cùng (mức hoàn chỉnh)

Mức để đạt điểm cao và trả lời được phản biện — đúng như phiếu đăng ký và kế hoạch tuần 5–7:

1. **Hệ thống chạy đầy đủ 1 monitor + 3 agent trên `main`** (mốc tuần 5, tag `v0.5`):
   bảng hiện 3 dòng số liệu thật cùng lúc; tắt 1 agent → OFFLINE → bật lại → ONLINE.
2. **Agent hoàn chỉnh:** đọc CPU load, % RAM bằng `OperatingSystemMXBean`, đếm số
   socket TCP đang mở (`conn`); gửi bản tin mỗi 2 giây; heartbeat UDP mỗi 2 giây; nhiều
   monitor kết nối cùng lúc; đóng socket đúng; log hoạt động và lỗi ra màn hình.
3. **Monitor hoàn chỉnh:** đọc `agents.txt`; kết nối song song nhiều agent; parse JSON;
   trạng thái CONNECTING / ONLINE / OFFLINE; timeout 10 giây không có bản tin → OFFLINE;
   tự động nối lại khi mất liên lạc; mỗi agent một luồng (`ExecutorService`).
4. **Giao diện hoàn chỉnh:** bảng 6 cột (Agent, CPU %, RAM %, Kết nối, Thời điểm, Trạng
   thái), tô màu Online xanh / Offline xám / vượt ngưỡng đỏ, cảnh báo khi CPU/RAM vượt
   ngưỡng, biểu đồ CPU/RAM thời gian thực bằng `Graphics2D`, cập nhật bảng từ luồng khác
   bằng `SwingUtilities.invokeLater`, vừa màn 1366×768.
5. **Lưu trữ hoàn chỉnh:** `metrics` ghi theo lô (`PreparedStatement` + batch, ngưỡng
   `Protocol.DB_BATCH_SIZE`), một luồng ghi riêng không chặn luồng mạng, chịu được mất
   kết nối DB mà không làm sập monitor; nạp lại lịch sử theo khoảng thời gian; index
   `(agent_id, ts)`.
6. **Chạy thật trên 2 máy:** đổi `agents.txt` sang IP máy kia, mở Windows Firewall (ghi
   hướng dẫn vào `README.md`), chạy thử qua LAN.
7. **Minh chứng và kiểm thử:**
   - ảnh Wireshark: TCP chỉ số + UDP heartbeat;
   - các lớp test có `main()`: `MetricRoundTripTest`, `AgentHandshakeTest`,
     `MonitorCoreTest`, `MetricDaoTest`, demo UI; biên bản lỗi + người sửa theo `CHECKLIST.md`;
   - chạy dài (agent 2 giờ, monitor 2 giờ) chứng minh không rò rỉ thread/socket/memory.
8. **Hồ sơ hoàn chỉnh:** code đóng băng ngày 6/1/2027 (tag `v1.0`, Release kèm báo cáo +
   slide), nộp hồ sơ 7/1/2027; báo cáo đủ chương theo mẫu khoa, slide đồng bộ, video demo
   dự phòng, mỗi thành viên trả lời được 3 câu về phần mình.

## 3. Sản phẩm bàn giao theo từng thành viên

### TV1 — Nguyễn Văn Trưởng (Trưởng nhóm · Giao thức & Agent · `protocol/`, `agent/`, việc Git)

- `Metric.java` (5 trường, `toJson`/`fromJson`) và `MetricRoundTripTest`.
- `Protocol.java`: cổng, chu kỳ 2 giây, timeout 10 giây, hằng dùng chung.
- `PROTOCOL.md` v1 (gồm luật bắt tay `HELLO <token>`, giới hạn 256 ký tự/HELLO, hạn
  chót tổng 5 s, giới hạn `conn`, nói rõ bảo mật chỉ là token, không mã hoá).
- `MetricCollector` (CPU, RAM, số socket), `AgentServer` (mỗi 2 giây gửi cho nhiều
  monitor, kiểm token), `HeartbeatSender` (UDP mỗi 2 giây).
- `AgentHandshakeTest` (12 ca), ảnh chụp Wireshark, log/soak 2 giờ.
- Việc Trưởng: repo + bảo vệ nhánh, duyệt + merge PR, tag `v0.5` (27/12/2026) và
  `v1.0` (6/1/2027), Release, rà commit cả nhóm thứ 7.
- Báo cáo: chương giao thức & Agent (bảng trường, sơ đồ TCP/UDP, ảnh Wireshark).

### TV2 — Nguyễn Đình Hoà (Monitor core · `monitor/core/`)

- `AgentConnection`: mở socket, gửi `HELLO`, đọc bản tin theo dòng, parse sang `Metric`,
  trạng thái CONNECTING / ONLINE / OFFLINE, timeout, tự nối lại có backoff.
- `MonitorManager`: `ExecutorService`, mỗi agent 1 task, truyền trạng thái ra ngoài.
- Sơ đồ lớp, `MonitorCoreTest` (nguồn dữ liệu giả khi chưa có agent thật).
- Báo cáo: chương thiết kế Monitor (sơ đồ lớp, mô tả thread/timeout/reconnect).

### TV3 — Nguyễn Ngọc Đông Nghi (Giao diện · `monitor/ui/`)

- `MonitorFrame`: bảng 6 cột, cập nhật bằng dữ liệu giả, nhận dữ liệu thật qua interface
  của TV2, tô màu trạng thái, cảnh báo vượt ngưỡng, biểu đồ CPU/RAM `Graphics2D`,
  `SwingUtilities.invokeLater`, vừa màn 1366×768.
- Demo UI với 500 dòng; ảnh chụp UI 3 trạng thái; bộ ảnh cuối cho slide.
- Báo cáo: chương giao diện (ảnh 3 trạng thái, giải thích biểu đồ).

### TV4 — Hồ Thúy Phượng (Lưu trữ, QA & đóng gói · `monitor/storage/`, `config/`, `db/`, `README.md`, script)

- `agents.txt` mẫu, `config/db.properties.example`, `Config` đọc `agents.txt` (bỏ dòng
  trống/comment, báo lỗi rõ).
- `db/schema.sql` (DB `sysmon`, bảng `metrics`, index `(agent_id, ts)`).
- `Db` (đọc `db.properties`, giữ 1 connection, reset khi lỗi), `MetricDao` (ghi theo lô
  `PreparedStatement` + batch, luồng ghi riêng, `findByAgent` nạp lịch sử).
- `MetricDaoTest`; script chạy 3 agent cổng 9001/9002/9003; `README.md` build/run + mở
  firewall; `CHECKLIST.md` + biên bản lỗi.
- Quay video demo dự phòng 7 màn; format báo cáo theo mẫu khoa, ghép chương; tổng hợp
  câu hỏi phản biện; nộp báo cáo + slide + phiếu thuyết minh + link GitHub.
- Báo cáo: chương lưu trữ + kiểm thử.

## 4. Sản phẩm chung của cả nhóm

- 1 file jar duy nhất chạy được cả hai vai trò bằng tham số dòng lệnh.
- Bảng `metrics` trên SQL Server ghi đủ 3 agent, đúng timestamp, nạp lại được lịch sử.
- Repo `WRTruong/26-27-HK1B-T6-CA34-23DTHE4_NHOM02` public: mỗi Issue 1 nhánh
  `feature/...` từ `main`, PR có 1 approve, tag `v0.5` và `v1.0`, Release đính kèm báo cáo + slide.
- Báo cáo (format mẫu khoa), slide, phiếu thuyết minh, video demo dự phòng.
- Minh chứng: ảnh UI 3 trạng thái, ảnh Wireshark, log chạy 2 máy, log soak 2 giờ,
  biên bản lỗi + người sửa.

## 5. Mốc không được trượt

| Mốc | Khi nào | Điều kiện đạt |
|---|---|---|
| Nộp phiếu đăng ký đề tài | Buổi 2 (hạn lớp: hết buổi 3) | Phiếu 9 mục đã nộp |
| Ghép tích hợp lần đầu | 26–27/12/2026 (buổi 7) | 1 monitor + 3 agent, bảng 3 dòng thật, tắt 1 agent → OFFLINE, tag `v0.5` |
| Hoàn thiện + chạy thật | 1–5/1/2027 | Timeout/reconnect, biểu đồ, cảnh báo, 2 máy, Wireshark |
| Đóng băng code + nộp bài | Đóng băng 6/1/2027; nộp 7/1/2027 (hạn lớp: hết buổi 9 — 9/1/2027) | Tag `v1.0`; báo cáo + slide + video + phiếu thuyết minh + source đã nộp |
