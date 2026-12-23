# PHÂN CÔNG CÔNG VIỆC — Đồ án Lập trình mạng máy tính

Đề tài: **Hệ thống giám sát sức khỏe máy chủ (Server Health Monitoring) theo mô hình
Agent – Monitor, truyền chỉ số qua TCP/UDP**

Nhóm 4 người · Java 22 (JDK 22.0.x) · Maven · Swing · lưu trữ SQL Server (JDBC)

Lịch lớp: **buổi 1–3 đăng ký nhóm và đề tài (hạn nộp phiếu: hết buổi 03) · thực hiện buổi 1 → hết buổi 09 ·
buổi 8, 9, 10 báo cáo (8/1, 9/1, 14/1/2027).**

> **Lịch chốt 21/12/2026:** buổi 6 = 25/12/2026, buổi 7 = 26/12/2026, buổi 8 = 8/1/2027,
> buổi 9 = 9/1/2027 (hạn nộp báo cáo), buổi 10 = 14/1/2027. Code **đóng băng 6/1/2027**;
> báo cáo + slide + video nộp **7/1/2027**. Chỗ ghi "Buổi 7" là việc làm trước khi đóng
> băng (4–6/1); lịch theo ngày ở `KE-HOACH-NGAY-VA-TUAN-4-THANH-VIEN.md` mục 0.
>
> **Tuần 1–5 (buổi 1–5) chỉ học và làm thủ tục, đã qua; dự án bắt đầu thực sự từ tuần 6
> (21/12/2026).**

---

## 1. Bảng tổng quan

| | Thành viên 1 — Nguyễn Văn Trưởng (mạng máy tính) | Thành viên 2 — Nguyễn Đình Hoà (CNPM) | Thành viên 3 — Nguyễn Ngọc Đông Nghi (CNPM) | Thành viên 4 — Hồ Thúy Phượng (HTTT) |
|---|---|---|---|---|
| **Vai trò** | **Trưởng nhóm** · Giao thức & Agent | Monitor core | Giao diện | Lưu trữ, QA & đóng gói |
| **Thư mục sở hữu** | `protocol/`, `agent/` | `monitor/core/` | `monitor/ui/` | `monitor/storage/`, `config/` |
| **Việc Git** | Giữ repo: tạo nhánh, bảo vệ nhánh, duyệt + merge PR, tag, release | chỉ push nhánh mình, mở PR | chỉ push nhánh mình, mở PR | chỉ push nhánh mình, mở PR |
| **Nhánh Git** | `feature/<MSSV>-issue-<số>-<tên>` | `feature/<MSSV>-issue-<số>-<tên>` | `feature/<MSSV>-issue-<số>-<tên>` | `feature/<MSSV>-issue-<số>-<tên>` |
| **Khối lượng code** | ~27% | ~27% | ~26% | ~20% + báo cáo, test |
| **Commit mục tiêu (5 tuần code)** | 15–20 | 15–20 | 15–20 | 12–18 |
| **Chương báo cáo** | Chương giao thức & Agent | Chương thiết kế Monitor | Chương giao diện | Chương lưu trữ + kiểm thử |

Nguyên tắc: mỗi người **sở hữu trọn một thư mục**, commit của mình nằm trong thư mục
đó. Không ai commit vào thư mục của người khác.

> **Đọc số cho đúng:** `TV1–TV4` trong các tài liệu là **số vai trò**, không phải số thứ
tự trong phiếu đăng ký đề tài (`NHOM02-DANGKYDETAICUOIKY.docx` đánh số 01. Nguyễn Văn
Trưởng, 02. Nguyễn Đình Hoà, 03. Hồ Thúy Phượng, 04. Nguyễn Ngọc Đông Nghi). Đối chiếu
với phiếu thì dùng **tên**, đừng dùng số — nếu không sẽ tưởng "03" trong phiếu là TV3.

---

## 2. Thành viên 1 (Nguyễn Văn Trưởng) — Giao thức & Agent (chuyên ngành mạng máy tính)

**Phụ trách:** `protocol/Metric.java`, `protocol/Protocol.java`, `agent/AgentServer.java`,
`agent/MetricCollector.java`, `agent/HeartbeatSender.java`

**Việc Git (trưởng nhóm — làm một lần ở buổi 2, sau đó duy trì mỗi tuần):**
- Tạo repo, `.gitignore`, `README.md` khung, mời 3 người làm collaborator.
- Bật bảo vệ `main` (cấm push trực tiếp, bắt buộc PR + 1 approve); tạo label, milestone
  và Issue #6–#15. Mỗi Issue có nhánh riêng `feature/<MSSV>-issue-<số>-<tên>` từ `main`;
  sau khi merge thì xoá nhánh.
- Là người **bấm merge** PR vào `main` sau khi có 1 approve (Rebase and merge hoặc
  Create a merge commit; không Squash and merge). Tác giả chỉ push và mở PR.
- Tạo tag `v0.5` (27/12/2026) và `v1.0` (6/1/2027); tạo Release đính kèm báo cáo + slide.
- Thứ 7 rà số commit của cả nhóm (lệnh và cách đọc ở `docs/QUY-TAC-REPO-MOI.md`
  mục 8) để biết ai tuần này chưa commit.

**Đầu việc:**
- **Buổi 1:** cùng nhóm chốt đề tài và nhận phần của mình; phác nhanh định dạng bản tin
  JSON để buổi sau cả nhóm dựa vào.
- **Buổi 2:** viết `PROTOCOL.md`, chốt định dạng bản tin **và luật bắt tay `HELLO <token>`**
  (đây là phần "bảo mật" của đề); viết `Metric` (toJson/fromJson)
  và một test nhỏ chứng minh hai chiều khớp nhau. **Đây là việc chặn cả nhóm, phải xong
  ngay trong buổi 2.**
- **Buổi 3–4:** `MetricCollector` đọc CPU load, % RAM, số socket đang mở bằng
  `com.sun.management.OperatingSystemMXBean`; `AgentServer` mở `ServerSocket`, accept,
  gửi bản tin mỗi 2 giây; `HeartbeatSender` gửi UDP.
- **Buổi 5:** phối hợp **ghép tích hợp lần đầu**; sửa lỗi kết nối phía agent.
- **Buổi 6:** đọc tham số `--port --name --token`, xử lý nhiều client đồng thời, đóng socket đúng
  cách, từ chối kết nối gửi sai token; chạy thử 2 máy thật (đổi IP trong `agents.txt`, mở Windows Firewall); bắt gói
  Wireshark (TCP chỉ số + UDP heartbeat) làm minh chứng.
- **Buổi 7:** rà code, xoá `TODO`; viết chương báo cáo về tầng vận chuyển, giao thức ứng
  dụng và phần bảo mật (token bắt tay, nói rõ giới hạn: không mã hoá đường truyền);
  đóng băng code phần mình.

**Bàn giao:** agent chạy được, gửi số liệu thật; `PROTOCOL.md` (gồm luật bắt tay + bảo mật);
ảnh chụp Wireshark; chương báo cáo.

---

## 3. Thành viên 2 (Nguyễn Đình Hoà) — Monitor core (CNPM, kiến trúc & đa luồng)

**Phụ trách:** `monitor/core/AgentConnection.java`, `monitor/core/MonitorManager.java`

**Đầu việc:**
- **Buổi 1:** cùng nhóm chốt đề tài; phác mô hình lớp (mỗi agent một thread, trạng thái
  CONNECTING / ONLINE / OFFLINE) để buổi 2 đưa vào `PROTOCOL.md`.
- **Buổi 2:** review `PROTOCOL.md` cùng Thành viên 1; vẽ sơ đồ lớp; tạo khung
  `AgentConnection`.
- **Buổi 3–4:** `AgentConnection` — mở socket, đọc bản tin theo dòng, parse sang `Metric`.
  Trong lúc chờ agent thật, test bằng dữ liệu giả; `MonitorManager` dùng `ExecutorService`
  quản lý nhiều agent.
- **Buổi 5:** phối hợp **ghép tích hợp lần đầu**; sửa lỗi đọc/parse.
- **Buổi 6:** cài timeout (không nhận bản tin trong N giây → OFFLINE) và reconnect; đảm
  bảo tắt một agent không ảnh hưởng agent khác; thử ngắt mạng giữa chừng.
- **Buổi 7:** rà code; viết chương giải thích kiến trúc đa luồng + sơ đồ lớp cho báo cáo;
  đóng băng code phần mình.

**Bàn giao:** client kết nối nhiều agent, mỗi agent một luồng, có timeout và reconnect;
sơ đồ lớp; chương báo cáo về thiết kế hệ thống.

---

## 4. Thành viên 3 (Nguyễn Ngọc Đông Nghi) — Giao diện (CNPM, lập trình ứng dụng)

**Phụ trách:** `monitor/ui/MonitorFrame.java` (và các class UI phụ nếu cần)

**Đầu việc:**
- **Buổi 1:** cùng nhóm chốt đề tài; liệt kê các cột bảng cần hiển thị (agentId, CPU, RAM,
  kết nối, thời điểm, trạng thái).
- **Buổi 2–3:** dựng khung `JFrame` + `JTable` đúng 6 cột. Dùng dữ liệu giả cứng,
  **không chờ Thành viên 2**.
- **Buổi 4:** nhận dữ liệu thật qua interface do Thành viên 2 cung cấp; cập nhật bảng an
  toàn từ luồng khác bằng `SwingUtilities.invokeLater`.
- **Buổi 5:** phối hợp **ghép tích hợp lần đầu**; sửa lỗi hiển thị.
- **Buổi 6:** tô màu dòng theo trạng thái (Online xanh, Offline xám, vượt ngưỡng đỏ);
  hiển thị cảnh báo khi CPU/RAM vượt ngưỡng; vẽ biểu đồ CPU/RAM realtime bằng `Graphics2D`.
- **Buổi 7:** chụp ảnh giao diện các trạng thái cho báo cáo + slide; viết chương giao diện;
  đóng băng code phần mình.

**Bàn giao:** giao diện chạy được với dữ liệu thật, có biểu đồ và cảnh báo; ảnh chụp các
màn hình; chương báo cáo về giao diện.

---

## 5. Thành viên 4 (Hồ Thúy Phượng) — Lưu trữ, QA & đóng gói (HTTT, cơ sở dữ liệu & hệ thống)

**Phụ trách:** `monitor/storage/Db.java`, `monitor/storage/MetricDao.java`,
`config/Config.java`, `config/db.properties`, `db/schema.sql`, `agents.txt`,
`README.md`, script build/chạy thử, `CHECKLIST.md`, nộp bài

**Đầu việc:**
- **Buổi 1:** cùng nhóm chốt đề tài; ghi biên bản nhóm, chuẩn bị mẫu phiếu đăng ký.
- **Buổi 2:** `agents.txt` mẫu (tên, IP, cổng, token), `config/db.properties.example`, `Config` đọc `agents.txt`
  (bỏ qua dòng trống và dòng comment). Việc tạo repo và nhánh do trưởng nhóm (TV1) làm.
- **Buổi 3–4:** viết `db/schema.sql` (bảng `metrics`) chạy được trên SQL Server; `Db` đọc
  `config/db.properties` và mở `Connection`; `MetricDao.insert` dùng `PreparedStatement`
  (+ batch); hàm nạp lại lịch sử theo khoảng thời gian.
- **Buổi 5:** phối hợp **ghép tích hợp lần đầu**; script chạy 3 agent cùng lúc
  (cổng 9001/9002/9003); viết `README.md` hướng dẫn build/chạy.
- **Buổi 6:** `CHECKLIST.md`; kiểm thử theo checklist, ghi lỗi + người sửa; chạy 2 máy thật.
- **Buổi 7:** **đóng băng code**; quay video demo dự phòng 7 màn; format báo cáo theo mẫu
  khoa, ghép các chương; nộp báo cáo + slide + phiếu thuyết minh + source trên GitHub.

**Vì sao phần này không chỉ là "viết câu SQL":**

| Việc | Thực chất là gì |
|---|---|
| Thiết kế bảng | Chọn kiểu dữ liệu cho `ts`, `created_at`; đặt index `(agent_id, ts)` để nạp lịch sử không quét cả bảng; quyết định có xoá dữ liệu cũ hay không |
| Ghi dữ liệu | `PreparedStatement` + batch; một luồng ghi riêng, **không** ghi trên luồng giao diện; xử lý mất kết nối DB mà không làm sập monitor |
| Cấu hình | `db.properties` + `.example`, `agents.txt`; không hard-code tài khoản; báo lỗi rõ khi thiếu driver hoặc sai mật khẩu |
| Đảm bảo chất lượng | `CHECKLIST.md`, chạy thử 3 agent, ghi bảng lỗi + người sửa, chạy lại sau khi sửa |
| Đóng gói | `README.md` build/run, script tạo DB, script chạy 3 agent, video demo dự phòng, format báo cáo, nộp bài |

Năm việc này chiếm phần lớn thời gian của TV4, trong khi code SQL chỉ khoảng 1/4. Đó là lý do
phần của TV4 **không** nhận thêm việc Git — việc Git thuộc trưởng nhóm.

**Bàn giao:** dữ liệu ghi và nạp lại đúng từ SQL Server; script tạo DB + bộ script chạy thử;
`CHECKLIST.md` + biên bản lỗi; báo cáo đã format; video demo dự phòng.

---

## 6. Mốc chung theo lịch chốt (21/12/2026)

| Ngày | Buổi | Việc chung | Ai chịu trách nhiệm chính |
|---|---|---|---|
| 21–24/12/2026 | — | `Metric`/`Protocol` + test; `MetricCollector`; `AgentServer`; `AgentConnection` + `MonitorManager` + `Main`; UI khung; `Config`; `Db`/`MetricDao` | Cả nhóm |
| 25/12/2026 | 06 | Chốt `PROTOCOL.md` v1; ghép thử monitor + 1 agent; sửa lỗi | TV1 + TV2 |
| 26–27/12/2026 | 07 | **Ghép tích hợp lần đầu** — 1 monitor + 3 agent; tag `v0.5` (muộn nhất 27/12) | Cả nhóm |
| 28–31/12/2026 | — | Timeout/reconnect, UDP heartbeat, bắt tay `HELLO` + token, biểu đồ, cảnh báo, script 3 agent, `README`/`CHECKLIST` | Cả nhóm |
| 1–3/1/2027 | — | Chạy 2 máy + mở firewall, ảnh Wireshark, sửa lỗi | TV1 + TV4 |
| 4–5/1/2027 | — | Soak 2 giờ, rà code, viết chương báo cáo, format báo cáo, làm slide | Cả nhóm |
| 6/1/2027 | — | **Đóng băng code**, tag `v1.0` + Release, quay video demo dự phòng | TV1 + TV4 |
| 7/1/2027 | — | **Nộp** báo cáo + slide + phiếu thuyết minh + link GitHub; tập demo | TV4 + cả nhóm |
| 8/1/2027 | 08 | Báo cáo đợt 1 | Cả nhóm |
| 9/1/2027 | 09 | Báo cáo đợt 2 — **hạn nộp báo cáo của lớp** | Cả nhóm |
| 14/1/2027 | 10 | Dự phòng: báo cáo cuối, phản biện | Cả nhóm |

**Luật quan trọng:** code **đóng băng từ 6/1/2027** (trước buổi 8). Buổi 8–10 (8–9/1,
14/1) chỉ trình bày và trả lời câu hỏi, không sửa code nữa (trừ lỗi làm demo không chạy
được).

**Hai hạn chót của lớp (theo đề cương):** nộp phiếu đăng ký đề tài **hết buổi 03**; nộp
báo cáo **hết buổi 09 (9/1/2027)**. Nhóm đặt hạn nội bộ sớm hơn: báo cáo nộp **7/1/2027**,
trước buổi 8 (8/1/2027).

Lịch chi tiết từng ngày trong tuần (T2 → CN) nằm ở `KE-HOACH-NGAY-VA-TUAN-4-THANH-VIEN.md`
mục 3; mục này chỉ giữ mốc và người chịu trách nhiệm.

---

## 7. Khối lượng commit dự kiến (để đối chiếu mỗi thứ 7)

Bảng này tính cho 5 tuần code (buổi 3–7), theo đúng phần việc ở mục 1–5. Dùng nó để biết
"đủ hay chưa", không dùng để chạy đua số lượng.

### 7.1. Tổng quan

| | TV1 (trưởng nhóm) | TV2 | TV3 | TV4 |
|---|---|---|---|---|
| Số file code | 5 | 3 (+ `Main.java`) | 3 | 3 |
| Dòng Java | ~470 | ~360 | ~500 | ~290 |
| Dòng tài liệu / script | ~120 (`PROTOCOL.md`, chương, ảnh Wireshark) | ~60 (sơ đồ lớp, chương) | ~50 (chương, ảnh chụp) | ~230 (`README`, `CHECKLIST`, `schema.sql`, script, báo cáo, video) |
| Tổng commit | **18–20** | **16–18** | **15–17** | **14–16** |
| Commit/tuần | 3–4 | 3–4 | 3–4 | 3 (tuần 5–7 dồn về tài liệu) |
| Kích thước mỗi commit | 30–90 dòng | 30–90 dòng | 40–120 dòng | 20–80 dòng |

### 7.2. Nội dung từng chuỗi commit

**TV1 — nhánh `feature/2380602416-issue-...`** (~19 commit): `Metric` khung 5 trường + `toJson` · `fromJson` +
test hai chiều · `PROTOCOL.md` v1 (tài liệu) · hằng số `Protocol` · `MetricCollector` đọc
CPU load · đọc % RAM · đếm socket (`conn`) · `AgentServer` mở `ServerSocket` + accept ·
gửi mỗi 2 giây · nhiều client cùng lúc · đọc `--port --name` · đóng socket đúng cách ·
`HeartbeatSender` UDP · bắt tay `HELLO` + kiểm token · log phía agent · sửa lỗi parse ·
cập nhật `PROTOCOL.md` theo thực tế ·
chương báo cáo giao thức · ảnh Wireshark vào `docs/`.

**TV2 — nhánh `feature/2380603624-issue-...`** (~17 commit): khung `AgentConnection` · đọc bản tin theo dòng ·
parse sang `Metric` · in console · `MonitorManager` + `ExecutorService` · timeout 10 giây →
OFFLINE · reconnect · tắt 1 agent không ảnh hưởng agent khác · `Main.java` đọc tham số ·
nối `Main` với manager · nối manager với UI · nối manager với phần ghi DB · sửa lỗi thread ·
kiểm tra không hard-code IP/port · sơ đồ lớp (tài liệu) · chương kiến trúc.

**TV3 — nhánh `feature/2380601432-issue-...`** (~16 commit): khung `JFrame` + `JTable` rỗng · 6 cột đúng tên · nạp dữ
liệu giả · cột trạng thái · cột thời điểm · canh độ rộng cột · tô màu theo trạng thái ·
cảnh báo vượt ngưỡng · `invokeLater` khi nhận dữ liệu thật · xử lý bảng rỗng / agent mới ·
biểu đồ CPU `Graphics2D` · biểu đồ RAM · chịu được 3 agent không giật · chỉnh cho màn
1366×768 · ảnh chụp 3 trạng thái vào `docs/screenshots/` · chương giao diện.

**TV4 — nhánh `feature/2380601796-issue-...`** (~15 commit): `db/schema.sql` (bảng + index) · `Db` đọc
`db.properties` · `MetricDao.insert` một dòng · ghi theo lô `addBatch` · `findByAgent` theo
khoảng thời gian · `Config` đọc `agents.txt` · `agents.txt` mẫu · `db.properties.example` ·
luồng ghi riêng (không chặn giao diện) · script bật 3 agent cổng 9001/9002/9003 ·
`README.md` · `CHECKLIST.md` · sửa lỗi sau kiểm thử · format báo cáo theo mẫu khoa ·
video demo.

### 7.3. Phân bổ theo tuần (*để đường commit trải đều*)

| Giai đoạn | TV1 | TV2 | TV3 | TV4 |
|---|---|---|---|---|
| 21–24/12 | 3 (repo, `Metric`, `PROTOCOL`) | 2 (khung `AgentConnection`, sơ đồ lớp) | 2 (khung `JFrame`+`JTable`) | 2 (`schema.sql`, `Config`) |
| 25–27/12 | 4 (collector, server) | 3 (parse, manager) | 4 (cột, dữ liệu giả) | 3 (`Db`, `MetricDao`) |
| 28–31/12 | 3 (UDP, nhiều client, lỗi) | 3 (timeout, reconnect) | 3 (dữ liệu thật, màu) | 3 (batch, script) |
| 1–3/1 | 2 (sửa lỗi ghép) | 2 | 2 | 2 (sửa lỗi, `README`) |
| 4–6/1 | 3 (token, Wireshark, 2 máy) | 2 | 2 (biểu đồ) | 3 (`CHECKLIST`, kiểm thử) |
| 7–9/1 | 2 (chương, đóng băng) | 2 (chương) | 2 (ảnh, chương) | 2 (báo cáo, video) |

### 7.4. Ba điều cần nhớ về khối lượng commit

1. **Đếm theo lần commit, nên đừng gộp.** TV3 viết một file 400 dòng mà commit một lần thì
   vừa khó đếm, vừa bị hỏi "tuần này làm gì"; chia khung → cột → màu → biểu đồ là tự nhiên.
2. **Commit tài liệu vẫn tính và nên tính.** TV4 có ít dòng code nhất nhưng nhiều file nhỏ;
   nếu chỉ đếm code thì TV4 trông nhẹ hơn thực tế, dù đã làm cả `README`, `CHECKLIST`,
   kiểm thử và ghép báo cáo.
3. **Không chạy đua số lượng.** 15–19 commit/người là mốc lành mạnh. Ai vọt lên 40 commit
   toàn sửa dấu cách thì dễ bị hỏi khó hơn là khen; ai chỉ 6–7 commit thường là đang gộp
   việc hoặc làm muộn.

---

## 8. Quy tắc phối hợp (ngắn, để không lệch)

Bốn luật thuộc về nhóm, không nằm trong tài liệu Git:

1. Ai cũng đọc `AGENTS.md` trước khi nhờ AI viết code; không commit code AI mà chưa
   đọc và chạy thử.
2. Cuối mỗi buổi, mỗi người nêu 1 câu: tuần này xong gì, tuần sau làm gì, đang bị
   chặn ở đâu.
3. Người commit phải giải thích được đoạn code mình thêm — chuẩn bị cho phần hỏi đáp
   ở buổi 8–10.
4. Editor ai nấy dùng (VS Code hay NetBeans đều được vì project Maven thuần, cùng một thư mục
   build/run được ở cả hai), nhưng **bản nộp và buổi báo cáo mở bằng NetBeans**, và không commit
   file cấu hình editor (`.vscode/`, `nbproject/`, `build/`) — xem `docs/QUY-TAC-REPO-MOI.md`
   mục 4.

Còn luật về nhánh, commit nhỏ, review, ai merge, file dùng chung: xem
**`docs/QUY-TAC-REPO-MOI.md` mục 1, 3–5** — đó là bản duy nhất, đừng chép lại ở đây.
