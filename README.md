# SysMon — Hệ thống giám sát sức khỏe máy chủ (Agent – Monitor, TCP/UDP)

Đồ án cuối kỳ môn **Lập trình mạng máy tính** — Nhóm 02, lớp 23DTHE4.

Agent Server chạy trên máy bị giám sát: mỗi 2 giây đo CPU load, phần trăm RAM đã dùng
và số kết nối đang mở rồi gửi bản tin JSON qua **TCP** cho Monitoring Client; gửi
heartbeat qua **UDP**. Monitoring Client kết nối nhiều agent cùng lúc (mỗi agent một
thread), hiển thị bảng bằng **Swing** và lưu dữ liệu vào **SQL Server** qua JDBC.

> **Trạng thái: khung sườn.** Repo mới bắt đầu từ khung sườn; code được viết dần theo
> từng Issue / Pull Request. Định dạng bản tin và luật trao đổi: xem `PROTOCOL.md`.
> Quy tắc làm việc: xem `CONTRIBUTING.md`.

---

## 1. Yêu cầu môi trường

| Thành phần | Phiên bản |
|---|---|
| JDK | 22.x (`pom.xml` đặt `maven.compiler.release=22`) |
| Maven | 3.9.x |
| Apache NetBeans | môi trường nộp bài/báo cáo |
| SQL Server | 2019/2022 (kể cả Express), bật TCP/IP + SQL Server Authentication |

Build:

```bash
mvn package
```

Kết quả: `target/sysmon.jar` — một file duy nhất, đã gói sẵn driver `mssql-jdbc`.

## 2. Cấu trúc (dự kiến)

```
├── pom.xml                  # Java 22, dependency duy nhất: mssql-jdbc
├── AGENTS.md                # quy tắc sinh code
├── PROTOCOL.md              # đặc tả giao thức (bản tin, HELLO, TCP/UDP, timeout)
├── CONTRIBUTING.md          # quy tắc làm việc nhóm, Issue, nhánh, commit, PR
├── CHECKLIST.md             # checklist trước khi mở PR và trước khi demo
├── agents.txt               # danh sách agent: tên ip cổng token
├── config/db.properties.example   # mẫu (db.properties thật không commit)
├── db/schema.sql            # tạo database sysmon + bảng metrics + index
└── src/main/java/vn/edu/sysmon/
    ├── Main.java            # khung: chọn vai trò agent/monitor bằng tham số
    ├── protocol/            # TV1: Metric, Protocol
    ├── agent/               # TV1: AgentServer, MetricCollector, HeartbeatSender
    ├── monitor/core/        # TV2: AgentConnection, MonitorManager
    ├── monitor/ui/          # TV3: MonitorFrame
    ├── monitor/storage/     # TV4: Db, MetricDao
    └── config/              # TV4: Config
```

## 3. Chạy (dự kiến khi code xong)

```bash
java -jar target/sysmon.jar agent   --port 9001 --name may-A --token abc123
java -jar target/sysmon.jar monitor --config agents.txt
```

Hướng dẫn chi tiết SQL Server, `agents.txt`, kiểm thử sẽ được bổ sung theo Issue.

## 4. Bảng ma trận đóng góp

| MSSV | Họ và Tên | Công việc đã thực hiện | Merge Requests |
|---|---|---|---|
| 2380602416 | Nguyễn Văn Trưởng | Giao thức, agent, kiểm thử | cập nhật mỗi tuần |
| 2380603624 | Nguyễn Đình Hoà | Monitor core, `Main` | cập nhật mỗi tuần |
| 2380601432 | Nguyễn Ngọc Đông Nghi | Giao diện | cập nhật mỗi tuần |
| 2380601796 | Hồ Thúy Phượng | Lưu trữ, cấu hình, QA, đóng gói | cập nhật mỗi tuần |
