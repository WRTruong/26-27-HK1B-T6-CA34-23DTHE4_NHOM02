# KẾ HOẠCH NGÀY & TUẦN — 4 thành viên

> **Ghi chú (repo mới):** quy trình Git theo `docs/QUY-TAC-REPO-MOI.md` — mỗi Issue 1 nhánh
> `feature/<MSSV>-issue-<số>-<tên>` từ `main`, PR cần 1 approve, Trưởng merge. Chỗ nào
> còn ghi `dev` hay `feat/*` là cách gọi cũ, hiểu là `main` và nhánh `feature/...`.

Đề tài: **Hệ thống giám sát sức khỏe máy chủ (Agent – Monitor, TCP/UDP)**
Java 22 (JDK 22.0.x) · Maven · **Apache NetBeans** (môi trường đề quy định) · Swing ·
lưu trữ SQL Server (JDBC)

> Code hằng ngày ai dùng editor nào cũng được (VS Code, NetBeans…): project Maven thuần nên
> cùng một thư mục build/run được ở cả hai, miễn `mvn -q package` xanh. Riêng **bản nộp và buổi
> báo cáo phải mở bằng NetBeans**, và không commit file cấu hình của editor (`.vscode/`,
> `nbproject/`, `build/`).

Lịch lớp (theo đề cương môn): **đăng ký nhóm và đề tài buổi 1–3, hạn nộp phiếu là hết
buổi 03 · thời gian thực hiện buổi 01 → hết buổi 09 · hạn nộp báo cáo là hết buổi 09 ·
báo cáo buổi 08, 09, 10.** Nhóm đặt hạn nội bộ sớm hơn hạn lớp để có đệm.

Tài liệu này trả lời hai câu: **mỗi người làm gì**, và **mỗi ngày / mỗi tuần làm gì**.
Bản đồ tổng thể (ai sở hữu thư mục nào, chương báo cáo nào) đã có trong
`PHAN-CONG-4-THANH-VIEN.md` — ở đây chỉ nói *nhịp làm việc*.

---

## 0. Lịch thực tế (chốt ngày 21/12/2026)

Lớp học 2 buổi/tuần (thứ 6, thứ 7). Lịch chốt: **buổi 6 = 25/12/2026, buổi 7 = 26/12/2026,
nghỉ 1–2/1/2027, buổi 8 = 8/1/2027, buổi 9 = 9/1/2027 (hạn lớp nộp báo cáo), buổi 10 =
14/1/2027 (dự phòng).** Thời gian code thật: **21/12/2026 → 6/1/2027**; đóng băng code
ngày 6/1, nộp báo cáo + slide + video ngày 7/1 (trước buổi 8).

**Tuần 1–5 (buổi 1–5) chỉ học và làm thủ tục, đã qua; dự án bắt đầu thực sự từ tuần 6
(21/12/2026).** Tuần 6–7 (21–26/12) là toàn bộ thời gian trên lớp: 21–24/12 dựng khung,
25/12 (buổi 6) chốt giao thức, 26/12 (buổi 7) ghép tích hợp lần đầu; sau đó tự làm ở nhà
đến 7/1.

| Ngày | Việc chung | Ai chính |
|---|---|---|
| 21–24/12/2026 (T2–T5) | Dựng khung từng phần: `Protocol`/`Metric` + test, `MetricCollector`, `AgentServer`, `AgentConnection`, `MonitorManager`, `Main`, `MonitorFrame` (dữ liệu giả), `Config`, `Db`/`MetricDao` | Cả nhóm |
| 25/12/2026 — **Buổi 6** | Chốt `PROTOCOL.md` v1; ghép thử monitor + 1 agent; sửa lỗi | TV1 + TV2 |
| 26/12/2026 — **Buổi 7** | **Ghép tích hợp lần đầu**: 1 monitor + 3 agent, bảng 3 dòng thật; chốt bản chạy được, tag `v0.5` (muộn nhất 27/12) | Cả nhóm |
| 28–31/12/2026 | Hoàn thiện: timeout/reconnect, UDP heartbeat, bắt tay token, biểu đồ, cảnh báo, script 3 agent, `README`/`CHECKLIST` | Cả nhóm |
| 1–3/1/2027 | Chạy 2 máy + mở firewall, ảnh Wireshark, sửa lỗi | TV1 + TV4 |
| 4–5/1/2027 | Soak 2 giờ, rà code + xoá `TODO`, viết chương báo cáo, format báo cáo, làm slide | Cả nhóm |
| 6/1/2027 (T4) | **Đóng băng code**, tag `v1.0` + Release, quay video demo dự phòng | TV1 + TV4 |
| 7/1/2027 (T5) | **Nộp** báo cáo + slide + phiếu thuyết minh + link GitHub; tập demo | TV4 + cả nhóm |
| 8/1/2027 (T6) — **Buổi 8** | Báo cáo đợt 1 | Cả nhóm |
| 9/1/2027 (T7) — **Buổi 9** | Báo cáo đợt 2 — **hạn nộp báo cáo của lớp** | Cả nhóm |
| 14/1/2027 (T5) — **Buổi 10** | Dự phòng: báo cáo cuối, phản biện | Cả nhóm |

**Đề cho tới hết buổi 09 (9/1/2027), nhưng nhóm chốt hạn nội bộ là 7/1/2027** vì buổi 8
(8/1) đã phải báo cáo. Các bảng "TUẦN 1–7" ở mục 3 lập lúc đầu theo 1 tuần/buổi; từ
21/12/2026 dùng lịch trong bảng trên: dồn nội dung tuần 1–4 vào 21–24/12, tuần 5 vào
25–27/12, tuần 6 vào 28/12–5/1, tuần 7 vào 6–7/1. Thứ tự công việc giữ nguyên.

Ai chịu trách nhiệm chính ở từng mốc, và nguyên tắc đóng băng code: xem
`PHAN-CONG-4-THANH-VIEN.md` mục 6. File này chỉ nói **lịch** và **nhịp làm việc**.

---

## 1. Ngân sách thời gian (chốt ngay từ đầu)

| Loại | Thời lượng | Ghi chú |
|---|---|---|
| Việc hằng ngày (mỗi người) | 45–75 phút | làm đúng **1 việc nhỏ**, không làm 5 việc dở |
| Họp đầu tuần | 30 phút (thứ 2) | chốt việc tuần, chia task, xem PR còn treo |
| Chạy thử chung cuối tuần | 45 phút (thứ 7) | chạy trên máy của người khác, không phải máy mình |
| Dự phòng | 1 buổi tối/tuần | chỉ dùng khi trượt tiến độ, không dùng để nghỉ |

Tổng mỗi người: khoảng **7–9 giờ/tuần**. Mức này đủ để mỗi tuần có 3–4 commit thật, không
phải thức đêm cuối kỳ.

**Một luật duy nhất cần nhớ:** mỗi ngày làm việc phải có **ít nhất 1 commit nhỏ**.
Ngày chỉ đọc tài liệu, vẽ sơ đồ, sửa báo cáo thì commit tài liệu/sơ đồ — vẫn tính.
Nhờ vậy người kiểm tra tỷ lệ commit trên GitHub thấy đường commit trải đều.

---

## 2. Việc lặp lại — hằng ngày và hằng tuần

### 2.1. Hằng ngày (ai cũng làm, theo đúng thứ tự này)

1. **5 phút — nhận việc:** mở task được giao từ hôm trước, `git pull` nhánh của mình.
   Không mở máy rồi mới nghĩ xem làm gì.
2. **45–60 phút — code đúng 1 việc:** việc đã ghi trong task, không tự mở rộng.
   Bí quá 20 phút → ghi câu hỏi vào nhóm chat rồi chuyển việc khác, **không ngồi im 2 tiếng**.
3. **10 phút — tự kiểm tra:** `mvn -q package` phải xanh, chạy thử phần mình vừa sửa.
4. **5 phút — commit + nhật ký:** commit 1 lần với message đúng quy ước
   (`feat: thêm heartbeat UDP`), rồi ghi 3 dòng vào nhật ký chung (mục 6).

### 2.2. Hằng ngày — khác nhau ở chỗ *kiểm tra cái gì*

| Người | Mỗi ngày phải tự chạy để chắc phần mình không hỏng |
|---|---|
| **TV1 — Giao thức & Agent** | Bật agent ở cổng 9001, xem bản tin in ra đúng 1 dòng JSON, đúng 5 trường, số CPU/RAM thay đổi thật |
| **TV2 — Monitor core** | Bật monitor nối 1 agent (hoặc nguồn giả), xem log: mỗi agent 1 thread, đóng không rò rỉ thread |
| **TV3 — Giao diện** | Mở `MonitorFrame`, thêm/sửa/xoá 1 dòng dữ liệu giả, xem bảng có treo, cột có bị cắt chữ |
| **TV4 — Lưu trữ, QA & đóng gói** | Chạy script 3 agent + monitor, mở SQL Server xem bảng `metrics` có dòng mới đúng timestamp, nạp lại lịch sử không lỗi |

### 2.3. Hằng tuần — nhịp cố định 7 ngày

| Ngày | Việc | Ai |
|---|---|---|
| **Thứ 2** | Họp 30': xem tuần trước xong gì, chốt 4–6 task nhỏ/người; xử lý PR còn treo | Cả nhóm |
| **Thứ 3 → thứ 5** | Làm việc cá nhân, mỗi ngày ≥1 commit; **thứ 4** mỗi người nhắn 1 câu tiến độ | Cả nhóm |
| **Thứ 6** | Mỗi người mở PR vào `main`; Trưởng merge sau khi có 1 approve; chạy `mvn package` + chạy thử trên `main` | Cả nhóm |
| **Thứ 7** | 45' chạy thử chung: mỗi người demo phần mình 5 phút, cả nhóm tìm lỗi, ghi thành task | Cả nhóm |
| **Chủ nhật** | Nghỉ (hoặc đệm bù nếu trượt) | — |

**Cuối mỗi tuần, TV1 (trưởng nhóm) chốt 3 con số:** số commit mỗi người, số task xong/đang
làm, và "tuần này có gì chưa ai làm"; TV4 ghi vào biên bản. Đây cũng là thứ giảng viên sẽ
hỏi ở buổi 8–10.

Trong các bảng tuần dưới đây, ô ghi **"Merge"** nghĩa là: người đó push nhánh mình và mở PR
vào `main`; **TV1 là người bấm merge** sau khi có 1 approve.

### 2.4. Việc chỉ làm một lần (đừng để rơi)

| Việc | Khi nào | Ai |
|---|---|---|
| Chốt đề tài + chia phần + ghi biên bản | Buổi 1 | Cả nhóm |
| **Nộp phiếu đăng ký đề tài** | Buổi 2 (hạn lớp: hết buổi 3) | Cả nhóm, TV4 nộp |
| Tạo repo + `.gitignore` + bảo vệ `main` + label/milestone/Issue | 21–22/12/2026 | TV1 |
| `agents.txt` mẫu + `config/db.properties.example` | 21–22/12/2026 | TV4 |
| Chốt `PROTOCOL.md` v1 | 25/12/2026 (buổi 6) | TV1 viết, TV2 review |
| Viết `README.md` build/run | 21–24/12/2026 | TV4 |
| Ghép tích hợp lần đầu trên `main` | 26–27/12/2026 (buổi 7) | Cả nhóm |
| Chạy thử 2 máy thật (đổi IP, mở firewall) | 1–3/1/2027 | TV1 + TV4 |
| Quay video demo dự phòng | 6/1/2027 | TV4 |
| **Đóng băng code** | **6/1/2027** (trước buổi 8 ngày 8/1) | Cả nhóm |
| Format báo cáo theo mẫu khoa, ghép chương | 4–6/1/2027 | TV4 |
| Nộp báo cáo + slide + **phiếu thuyết minh đề tài** + source trên GitHub | **7/1/2027** (hạn lớp: hết buổi 9 — 9/1/2027) | TV4 (TV1 đưa link repo + tag `v1.0`) |
| Tập thuyết trình + chuẩn bị câu hỏi phản biện | 7/1/2027 (trước buổi 8) | Cả nhóm |

---

## 3. Kế hoạch chi tiết theo tuần (thứ 2 → chủ nhật)

> **Lịch áp dụng từ 21/12/2026:** xem bảng ở mục 0. Các khối "TUẦN 1–7" dưới đây là nội dung
> công việc lúc lập kế hoạch (1 tuần/buổi); ngày thực tế theo mục 0 — dồn tuần 1–4 vào
> 21–24/12, tuần 5 vào 25–27/12, tuần 6 vào 28/12–5/1, tuần 7 vào 6–7/1.

### TUẦN 1 (buổi 1) — Đăng ký nhóm, chốt đề tài

**Mục tiêu tuần:** có nhóm, có đề tài, mỗi người biết chính xác mình làm gì; phiếu đăng ký
điền xong 9 mục để buổi 2 chỉ việc nộp (hạn lớp là hết buổi 3, nộp sớm một buổi).

| Ngày | TV1 (Trưởng, mạng) | TV2 (Hoà, CNPM) | TV3 (Nghi, CNPM) | TV4 (Phượng, HTTT) |
|---|---|---|---|---|
| T2 | Họp chốt đề tài, nhận phần Giao thức & Agent | Họp, nhận phần Monitor core | Họp, nhận phần Giao diện | Họp, nhận phần Lưu trữ, QA & đóng gói; ghi biên bản |
| T3 | Phác định dạng bản tin JSON (5 trường) | Phác mô hình lớp + 3 trạng thái agent | Liệt kê 6 cột bảng cần hiển thị | Điền mục 1–3 phiếu đăng ký (tên đề tài, giao thức) |
| T4 | Viết phần "chức năng phía server" cho phiếu | Viết phần "kiến trúc, đa luồng" cho phiếu | Viết phần "chức năng phía client, giao diện" | Gộp phiếu, đếm từ mô tả 200–300 từ |
| T5 | Đọc lại phiếu, góp ý phần của mình | Kiểm tra phiếu khớp với mô hình lớp | Vẽ nháp giao diện ra giấy, chụp gửi nhóm | Rà toàn bộ phiếu, in/chuyển PDF |
| T6 | Họp 30': chốt 5 tuần code, mốc buổi 5 | Nhận task tuần 2 | Nhận task tuần 2 | Nhận task tuần 2; xin chữ ký cả nhóm |
| T7 | Lập repo trên GitHub, `.gitignore`, 4 nhánh, mời 3 người vào | Đọc trước `ExecutorService` | Xem lại ví dụ `JTable` | Đọc mẫu báo cáo của khoa; ghi lại máy ai có JDK/Maven/SQL Server |
| CN | Nghỉ | Nghỉ | Nghỉ | Nghỉ |

---

### TUẦN 2 (buổi 2) — Nộp phiếu + dựng khung (tuần bận nhất về thủ tục)

**Mục tiêu tuần:** **nộp phiếu đăng ký đề tài**; repo có khung chạy được; `PROTOCOL.md` v1
được chốt; cả 4 máy build được từ repo.

| Ngày | TV1 | TV2 | TV3 | TV4 |
|---|---|---|---|---|
| T2 | Họp; tạo repo, `.gitignore`, bảo vệ `main`, Issue; viết `Metric.java` (5 trường + `toJson`/`fromJson`) | Họp; vẽ sơ đồ lớp, gửi nhóm | Dựng `JFrame` + `JTable` rỗng đúng 6 cột | Họp; `agents.txt` mẫu, `db.properties.example`, khung `Config` |
| T3 | Viết `Protocol.java` (cổng, chu kỳ 2s, timeout 10s) + test `Metric` hai chiều | Khung `AgentConnection`: mở socket, đọc theo dòng | Nạp dữ liệu giả cứng vào bảng, canh độ rộng cột | `Config` đọc `agents.txt`, bỏ dòng trống/comment |
| T4 | Viết `PROTOCOL.md`, mở PR | Review PR `PROTOCOL.md` | Chỉnh font, màu, tiêu đề cột | `db/schema.sql` + khung `Db`/`MetricDao`: ghi 1 dòng có timestamp |
| T5 | **Nộp phiếu đăng ký đề tài** (cả nhóm ký); sửa `PROTOCOL.md` theo góp ý | Merge `PROTOCOL.md`; merge nhánh mình | Merge nhánh; sửa lỗi biên dịch | Merge nhánh; viết `README.md` build/run |
| T6 | Chạy `mvn package` trên `main` | Chạy thử trên `main` | Chạy thử trên `main` | Kiểm `.gitignore` không bỏ sót file; ghi biên bản |
| T7 | Chạy thử chung: cả nhóm clone repo về **máy từng người** và build | | | Ghi lại lỗi môi trường (JDK/Maven), tạo task |
| CN | Đệm: sửa lỗi môi trường nếu có | | | |

**Xong tuần 2 nghĩa là:** 4 máy đều build được từ repo (không còn "máy tôi chạy được máy
bạn không"), và phiếu đã nộp trước hạn lớp (hết buổi 3) một buổi.

---

### TUẦN 3 (buổi 3) — Giao thức chạy được, UI đứng độc lập

**Mục tiêu tuần:** agent đọc được CPU/RAM thật; giao diện đầy đủ với dữ liệu giả,
**không chờ** phần mạng; mỗi người có phần chạy được riêng.

| Ngày | TV1 | TV2 | TV3 | TV4 |
|---|---|---|---|---|
| T2 | `MetricCollector`: CPU load + % RAM bằng `OperatingSystemMXBean` | `AgentConnection`: parse dòng → `Metric`, in console | Thêm cột trạng thái + cột thời điểm | `MetricDao`: ghi nhiều dòng bằng `PreparedStatement` + batch |
| T3 | Đếm số socket TCP đang mở (`conn`) | Nguồn dữ liệu giả để test khi chưa có agent thật | Bảng tự cập nhật từ `List<Metric>` giả | Index `(agent_id, ts)` + câu `SELECT` lịch sử theo khoảng thời gian |
| T4 | `AgentServer`: `ServerSocket`, accept, gửi mỗi 2 giây | `MonitorManager`: `ExecutorService`, mỗi agent 1 task | Tô màu dòng theo trạng thái | Hàm nạp lại lịch sử từ SQL Server (`findByAgent`) |
| T5 | Đọc tham số `--port --name`, đóng socket đúng cách | Ghi `// TODO(TV2)` chỗ timeout/reconnect | Canh lỗi: bảng 500 dòng có bị chậm | Script chạy 3 agent cổng 9001/9002/9003 |
| T6 | Merge; agent chạy 2 tiếng không rò rỉ | Merge; monitor nối được agent thật lần đầu | Merge; chụp ảnh UI 3 trạng thái | Merge; chạy script, kiểm dữ liệu trong bảng `metrics` |
| T7 | Chạy thử chung: TV1 bật agent, TV2 bật monitor **trên máy TV3**, TV3 xem bảng | | | Ghi lỗi + task tuần 4 |
| CN | Nghỉ | Nghỉ | Nghỉ | Nghỉ |

**Xong tuần 3 nghĩa là:** số CPU/RAM hiện ra là số thật của máy, không phải số gõ tay.

---

### TUẦN 4 (buổi 4) — Hai nửa nối vào nhau

**Mục tiêu tuần:** monitor nhận được bản tin thật từ agent; dữ liệu chảy vào bảng và vào
SQL Server. Cuối tuần phải sẵn sàng cho buổi ghép tích hợp.

| Ngày | TV1 | TV2 | TV3 | TV4 |
|---|---|---|---|---|
| T2 | `HeartbeatSender` gửi UDP mỗi 2 giây | Timeout: 10 giây không có bản tin → OFFLINE | Nhận dữ liệu thật qua interface TV2 cung cấp | Kiểm ghi 1000 bản tin: thời gian, batch, không rò rỉ connection |
| T3 | Xử lý nhiều client cùng lúc, đóng đúng luồng | Reconnect: agent OFFLINE tự nối lại | `SwingUtilities.invokeLater` — cập nhật bảng từ luồng khác | Đo thời gian khởi động monitor khi có 3 agent |
| T4 | Log phía agent để đối chiếu khi lỗi | Đảm bảo tắt 1 agent không ảnh hưởng agent khác | Xử lý bảng rỗng / agent mới xuất hiện | Viết `CHECKLIST.md` (≤10 dòng) |
| T5 | Sửa lỗi parse phía agent | Review code UI, góp ý trước khi merge | Sửa lỗi hiển thị, canh chữ bị cắt | Chạy 3 agent liên tục 30 phút, ghi lỗi |
| T6 | Merge; kiểm tra agent + monitor chạy cùng máy | Merge; kiểm tra log đa luồng | Merge; xem bảng với 3 agent | Merge; cập nhật `README.md` |
| T7 | **Tổng duyệt trước buổi 5:** 1 monitor + 3 agent trên một máy, bảng hiện 3 dòng | | | Ghi danh sách lỗi còn lại cho buổi 5 |
| CN | Đệm: sửa lỗi chặn buổi ghép | | | |

---

### TUẦN 5 (buổi 5) — GHÉP TÍCH HỢP LẦN ĐẦU (mốc quan trọng nhất)

**Mục tiêu tuần:** cuối tuần này, chạy **1 monitor + 3 agent**, bảng hiện 3 dòng số liệu thật
cùng lúc, tắt 1 agent thì dòng đó chuyển OFFLINE. Trượt mốc này thì mọi thứ sau dồn lại.

| Ngày | TV1 | TV2 | TV3 | TV4 |
|---|---|---|---|---|
| T2 | Sửa lỗi kết nối phía agent | Sửa lỗi đọc/parse phía core | Sửa lỗi hiển thị khi có nhiều agent | Chạy script 3 agent + monitor, ghi lỗi |
| T3 | Kiểm tra đóng/mở lại agent nhiều lần | Kiểm tra thứ tự bản tin, mất gói | Kiểm tra thứ tự dòng, agent mới xuất hiện | Kiểm bảng `metrics` có đủ 3 nguồn, đúng timestamp |
| T4 | Log rõ ràng để cả nhóm đọc khi lỗi | Dọn `TODO` đã xong, ghi `TODO` còn lại | Bảng không giật khi 3 agent gửi cùng lúc | Đo tài nguyên khi chạy 3 agent |
| T5 | **Ghép trên `main`** — cả nhóm ngồi cùng 1 tiếng | | | |
| T6 | Chạy lại toàn bộ: 3 agent → tắt 1 → OFFLINE → bật lại → ONLINE | | | Ghi biên bản + danh sách lỗi |
| T7 | Chạy thử chung, chốt "bản chạy được"; tạo tag `v0.5` | | | Ghi chú bản chạy được vào biên bản |
| CN | Nghỉ | Nghỉ | Nghỉ | Nghỉ |

**Luật riêng của tuần này:** thứ 5–7 **không ai code tính năng mới**, chỉ sửa lỗi ghép.
Tính năng mới để tuần 6.

---

### TUẦN 6 (buổi 6) — Hoàn thiện và chạy thật

**Mục tiêu tuần:** có timeout/reconnect, biểu đồ, cảnh báo; chạy được trên **2 máy thật**;
có minh chứng Wireshark.

| Ngày | TV1 | TV2 | TV3 | TV4 |
|---|---|---|---|---|
| T2 | Bắt gói Wireshark: TCP chỉ số + UDP heartbeat, lưu ảnh | Gia cố timeout/reconnect, thử ngắt mạng giữa chừng | Vẽ biểu đồ CPU/RAM realtime bằng `Graphics2D` | Kiểm thử theo `CHECKLIST.md`, ghi lỗi + người sửa |
| T3 | Chạy thử 2 máy: sửa `agents.txt` sang IP máy kia, mở Windows Firewall | Sửa lỗi phát hiện khi ngắt mạng | Biểu đồ chịu được 3 agent, không giật | Viết hướng dẫn mở firewall vào `README.md` |
| T4 | Viết chương báo cáo: tầng vận chuyển, vì sao TCP cho chỉ số / UDP heartbeat | Viết chương: kiến trúc đa luồng + sơ đồ lớp | Viết chương: giao diện + ảnh chụp các trạng thái | Bắt đầu ghép chương, format theo mẫu khoa |
| T5 | Rà code, xoá `TODO` đã xong | Rà code, kiểm tra không hard-code IP/port | Rà UI trên màn nhỏ (1366×768) | Kiểm tra báo cáo đủ mục theo mẫu |
| T6 | Merge; `mvn package` sạch | Merge; chạy 2 giờ xem thread/memory | Merge; chụp bộ ảnh cuối cho slide | Merge; cập nhật `README.md` |
| T7 | Chạy thử chung trên 2 máy, ghi lỗi còn lại | | | Tổng hợp lỗi, chia việc tuần 7 |
| CN | Đệm: sửa lỗi còn lại | | | |

---

### TUẦN 7 (buổi 7) — ĐÓNG BĂNG CODE, chốt báo cáo, nộp bài

**Mục tiêu tuần:** code đóng băng sau thứ 5; báo cáo + slide + video + source nộp xong
trong buổi 7 — sớm hơn hạn lớp (hết buổi 9) hai buổi, để nếu giảng viên gọi báo cáo ngay
buổi 8 thì đã sẵn sàng. Đây là tuần quyết định điểm giấy tờ.

| Ngày | TV1 | TV2 | TV3 | TV4 |
|---|---|---|---|---|
| T2 | Sửa nốt lỗi phần agent (lỗi cuối cùng được sửa) | Sửa nốt lỗi core | Sửa nốt lỗi UI | Chạy toàn bộ checklist lần cuối, ghi kết quả |
| T3 | Chương giao thức: bảng trường, sơ đồ TCP/UDP, ảnh Wireshark | Chương thiết kế: sơ đồ lớp, mô tả thread/timeout/reconnect | Chương giao diện: ảnh 3 trạng thái, giải thích biểu đồ | **Quay video demo dự phòng** (7 màn) |
| T4 | Đọc lại chương của mình, sửa lỗi chính tả | Đọc chéo chương của TV1 | Đọc chéo chương của TV4 | Ghép báo cáo hoàn chỉnh, làm mục lục, đánh số hình |
| T5 | **Đóng băng code** (tag `v1.0`); từ đây chỉ sửa lỗi làm demo không chạy | | | In/chuyển PDF bản cuối |
| T6 | Làm slide phần mình (2–3 slide) | Làm slide phần mình | Làm slide phần mình | Gộp slide, thống nhất mạch trình bày |
| T7 | Tập demo lần 1, bấm giờ, mỗi người 2 phút | | | **Nộp:** báo cáo + slide + phiếu thuyết minh + link GitHub |
| CN | Nghỉ | Nghỉ | Nghỉ | Nghỉ |

---

### TUẦN 8–10 (buổi 8, 9, 10) — Báo cáo

Code đã đóng băng. Ba buổi này chỉ có ba việc: trình bày, trả lời, và sửa nếu demo hỏng.

| Thời điểm | Việc | Ai |
|---|---|---|
| Ngày trước buổi 8 | Chạy lại demo trên **máy sẽ dùng để báo cáo** (không phải máy quen); kiểm tra máy đó đã có SQL Server + database `sysmon` chưa, và máy chiếu/độ phân giải | TV4 + cả nhóm |
| Ngày trước buổi 8 | Mỗi người tự trả lời 3 câu về phần mình (ví dụ: vì sao TCP cho chỉ số, vì sao UDP cho heartbeat, timeout tính thế nào) | Cả nhóm |
| Buổi 8 | Báo cáo đợt 1: trình bày toàn bộ hệ thống, demo trực tiếp | Cả nhóm, TV1 mở đầu |
| Giữa buổi 8 và 9 | Ghi lại câu hỏi giảng viên đã hỏi + câu trả lời đúng; sửa slide/báo cáo nếu cần | TV4 tổng hợp |
| Buổi 9 | Báo cáo đợt 2: đi sâu phần bị hỏi, demo các màn còn lại (Wireshark, lưu trữ, 2 máy) | Cả nhóm |
| Buổi 10 | Báo cáo cuối + phản biện: ai cũng trả lời được về đoạn code mình commit | Cả nhóm |

Nếu demo hỏng ngay trên lớp: chuyển sang **video dự phòng** đã quay ở tuần 7, và trình bày
bằng ảnh chụp. Đây là lý do phải quay video sớm, không phải để cho đẹp.

---

## 4. Phân loại việc để không nhầm

| Loại việc | Ví dụ | Ai làm | Tần suất |
|---|---|---|---|
| **Code trong thư mục mình** | `MetricCollector`, `AgentConnection`, cột bảng, `MetricDao` | Đúng chủ sở hữu | Hằng ngày |
| **Review** | đọc PR của người khác, góp ý trước khi merge | Người được nhờ, mỗi tuần ≥1 lần | Hằng tuần |
| **Tài liệu** | chương báo cáo, slide, `README.md`, `CHECKLIST.md` | Mỗi người viết chương của mình; TV4 ghép | Hằng tuần (tuần 6–7 dày hơn) |
| **Việc chung** | nộp phiếu, ghép tích hợp, tập demo, họp | Cả nhóm | Theo mốc |
| **Việc đệm khi ai bận** | viết test cho phần mình, soạn câu hỏi demo, kiểm tra trên máy khác, chụp ảnh minh chứng | Người đang rảnh | Khi cần |

**Không có việc "giúp người khác code"**: người bận thì nhận việc đệm, còn thư mục của ai
người đó commit — để tỷ lệ commit trên GitHub phản ánh đúng thật.

---

## 5. Cách tự kiểm tra công bằng mỗi tuần

Lệnh `git shortlog`, cách đọc con số và mốc lành mạnh (3–5 commit/người/tuần) nằm ở
**`docs/QUY-TAC-REPO-MOI.md` mục 8** — chỉ giữ một bản để không lệch số.

Việc ở đây chỉ là: thứ 7 chạy lệnh đó, ai 0 commit trong tuần thì hỏi ngay, đừng để 6/1
mới biết.

---

## 6. Mẫu nhật ký chung (ghi trong nhóm chat / biên bản nhóm)

Mỗi người, mỗi ngày làm việc, thêm đúng 3 dòng:

```
2026-11-24 | TV1 | xong: Metric.fromJson + test hai chiều | tiếp: đếm conn trong MetricCollector | vướng: chưa rõ cách đếm socket
```

Ba dòng này giải quyết 3 việc cùng lúc: biết ai đang làm gì, biết ai đang bị chặn, và có
sẵn nội dung để viết chương "quá trình thực hiện" mà không phải nhớ lại.

---

## 7. Bốn điều dễ sai nhất (đọc lại mỗi thứ 2)

1. **Tưởng còn nhiều thời gian.** Đề ghi hạn nộp báo cáo là hết buổi 09 (9/1/2027), nhưng
   buổi 8 (8/1) đã phải báo cáo; thời gian code thật chỉ là 21/12/2026 → 6/1/2027. Việc
   giấy tờ và repo phải xong trong 21–24/12.
2. **Ai cũng chờ nhau.** 21–24/12: TV3 không chờ TV2 (dùng dữ liệu giả), TV2 không chờ TV1
   (dùng nguồn giả). Ai cũng có việc chạy được một mình.
3. **Để dồn đến cuối mới ghép.** Mốc ghép là **26–27/12 (buổi 7)**, và từ 21/12 mỗi ngày
   đều chạy thử chung — lỗi phát hiện sớm rẻ hơn nhiều lần.
4. **Sửa code trong lúc báo cáo.** Đóng băng từ 6/1/2027. Buổi 8–10 (8–9/1, 14/1) sửa code
   là cách chắc chắn nhất để bản demo trên lớp khác bản đã nộp.
