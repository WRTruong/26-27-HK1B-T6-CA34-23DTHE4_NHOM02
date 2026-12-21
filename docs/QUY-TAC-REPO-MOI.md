# QUY TẮC LÀM VIỆC TRÊN REPO MỚI (áp dụng từ 19/12/2026)

> Tài liệu chuẩn của nhóm cho repo mới; bản tóm tắt hằng ngày ở `CONTRIBUTING.md`.

Thay cho `GIT-WORKFLOW-4-THANH-VIEN.md` (bản cũ chỉ áp dụng cho repo `WRTruong/sysmon`).
Repo mới: mở đầu bằng khung sườn, code viết lại từ đầu bằng các commit theo Issue.

## 1. Repo và nhánh

- Tên repo: `26-27-HK1B-T6-CA34-23DTHE4_NHOM02` (mã lớp `26-27-HK1B-T6-CA34-23DTHE4` + `_NHOM02`).
- Nhánh chính duy nhất: `main` (Protected — cấm push trực tiếp, bắt buộc PR + 1 người khác nhận xét và approve).
- Không dùng `dev`, `feat/agent`, `feat/ui`... như repo cũ. Mỗi Issue 1 nhánh mới từ
  `main`: `feature/<MSSV>-issue-<số>-<tên_ngắn>` (chữ thường, không dấu, gạch nối).
- Sau khi merge: xoá nhánh; Issue tiếp theo tạo nhánh mới từ `main` mới nhất.
- Không force-push lên `main` hay nhánh đang có PR mở.

## 2. Danh tính khi commit

- Mỗi người cấu hình **một lần trên máy cá nhân, ngay sau khi clone, trước commit đầu tiên**:
  ```bash
  git config --global user.name "2380603624_NguyenDinhHoa"
  git config --global user.email "<email_sinh_vien>"
  ```
  Dùng `--global` theo quy trình của giảng viên (cấu hình trên máy cá nhân); mọi repo trên
  máy dùng chung danh tính này. Không đổi username GitHub.
- Kiểm tra trước khi commit: `git log -1 --format="%an <%ae>"` (commit đầu chưa có thì
  xem `git config --global user.name`).
- Không commit thay người khác, không sửa `--author`, không dùng tài khoản người khác.
- Email nên nằm trong tài khoản GitHub của người đó để GitHub liên kết đóng góp.

## 3. Issue (Task Board)

- Mỗi việc (dù nhỏ) phải có Issue **trước khi code**.
- Mỗi Issue gán cho **đúng 1 người** chịu trách nhiệm chính.
- Mỗi Issue có ít nhất 1 label (`backend`, `frontend`, `database`, `docs`, `bug`,
  `enhancement`) và thuộc 1 milestone (`Tuần 3` … `Tuần 7`).
- PR ghi `Closes #<số>` để Issue tự đóng khi merge.

## 4. Commit

- Theo Conventional Commits: `<loại>: <mô tả ngắn, thì hiện tại, không dấu chấm cuối>`.
  Chỉ dùng 4 loại: `feat`, `fix`, `refactor`, `docs`.
- Một commit một việc, khoảng 30–90 dòng thay đổi; commit nhỏ, nhiều lần trong ngày.
- Không commit: `target/`, `*.class`, `*.jar`, `*.zip`, `.idea/`, `.vscode/`, `nbproject/`,
  `build/`, `config/db.properties`, `*.log` (đã có trong `.gitignore`).
- Không commit rỗng chỉ để đẹp số; không gom cả tuần vào 1–2 commit cuối ngày cuối
  (big bang commit → có thể bị hủy điểm quá trình).

## 5. Pull Request và review

- Mỗi PR phải có mô tả: **làm gì, ảnh hưởng module nào, cách chạy thử, `Closes #<số>`**,
  kèm **ảnh chụp màn hình** chứng minh đã chạy thành công.
- Bắt buộc **ít nhất 1 thành viên khác** review: để lại **nhận xét** (comment) trên PR, sau đó mới bấm **Approve**.
- Cấm tự mở PR rồi tự Approve; tác giả không tự merge.
- Trưởng (TV1) là người bấm merge vào `main` sau khi đã có approve.
- Kiểu merge: chọn **Rebase and merge** (giữ nguyên author `MSSV_HoTen` của từng
  commit, lịch sử thẳng) hoặc **Create a merge commit** (có thêm commit merge mang
  tài khoản GitHub của Trưởng). **Không dùng Squash and merge** vì GitHub ghi lại
  author thành tài khoản GitHub, mất tên `MSSV_HoTen`.
- Review chéo cố định: TV1↔TV2, TV3↔TV4 (ai cũng đọc code người khác, chuẩn bị phản biện).
- Người review kiểm: `mvn package` qua, commit đúng loại, không sửa file ngoài phần mình,
  không hard-code IP/cổng/token/tài khoản DB, SQL dùng `PreparedStatement`, không có file rác.

## 6. Phân công thư mục và file dùng chung

| Người | Thư mục / file phụ trách |
|---|---|
| TV1 — Trưởng `2380602416` | `protocol/`, `agent/`, `PROTOCOL.md`, test agent |
| TV2 — Hoà `2380603624` | `Main.java`, `monitor/core/` |
| TV3 — Nghi `2380601432` | `monitor/ui/` |
| TV4 — Phượng `2380601796` | `config/`, `db/`, `monitor/storage/`, `README.md`, `CHECKLIST.md`, script |

- Không commit vào thư mục của người khác. Cần sửa file dùng chung (`pom.xml`,
  `.gitignore`, `agents.txt`, `README.md`) → mở Issue riêng, ghi rõ lý do, chủ sở hữu review.
- Không thêm dependency ngoài `mssql-jdbc`; test viết bằng lớp có `main()`.

## 7. README và bảng ma trận đóng góp

- `README.md` ở thư mục gốc có bảng (Phượng phụ trách cập nhật mỗi tuần bằng PR):

  | MSSV | Họ và Tên | Công việc đã thực hiện | Merge Requests |
  |---|---|---|---|
  | 2380602416 | Nguyễn Văn Trưởng | … | !... |
  | 2380603624 | Nguyễn Đình Hoà | … | !... |
  | 2380601432 | Nguyễn Ngọc Đông Nghi | … | !... |
  | 2380601796 | Hồ Thúy Phượng | … | !... |

- Số MR/PR lấy từ trang Pull requests (hoặc `git log --merges`).

## 8. Nhịp làm việc

- Mỗi người: 1–2 commit/ngày, tối thiểu 2–3 commit/tuần; ít nhất 1 PR/tuần.
- Thứ 7 hằng tuần Trưởng chạy `git shortlog -sne --all` để biết ai chưa commit.
- Mốc (lịch chốt 21/12/2026): 27/12/2026 tag `v0.5`; 6/1/2027 đóng băng code, tag `v1.0`
  + Release đính kèm báo cáo + slide; 7/1/2027 nộp báo cáo; báo cáo buổi 8–9 (8–9/1/2027).
- Không để việc dồn vào 1–2 ngày trước hạn nộp.

## 9. Giải thích code (bảo vệ cuối kỳ)

- Mỗi người phải giải thích được logic đoạn code do chính tài khoản mình commit.
- Không giải thích được (code người khác viết, hoặc code AI mà không hiểu) → hủy điểm cá nhân.
- Trước khi commit: đọc lại, hiểu, chạy thử; với mỗi commit tự ghi nhớ "làm gì, vì sao
  chọn cách này, giới hạn gì".

## 10. Sự cố thường gặp

| Tình huống | Cách xử lý |
|---|---|
| Sai tên/email khi commit | Sửa `git config --global`, commit sau đúng; không viết lại lịch sử đã push |
| Lỡ commit `target/` | `git rm -r --cached target` rồi commit lại |
| Lỡ commit `config/db.properties` có mật khẩu | Đổi mật khẩu SQL Server ngay, không chỉ xoá file |
| Push bị từ chối (nhánh trên GitHub mới hơn) | `git pull --rebase origin main` rồi push lại |
| Conflict khi rebase | Sửa file có `<<<<<<<`, `git add`, `git rebase --continue`; bỏ: `git rebase --abort` |
| Quên tạo nhánh, lỡ code trên `main` local | `git checkout -b feature/...`, commit ở nhánh mới, không push `main` |

## 11. Việc bị cấm

- Push trực tiếp vào `main`; merge khi chưa có approve; tự approve PR của mình; Approve mà không để lại nhận xét.
- Force-push `main`.
- Commit thay người khác hoặc gộp code người khác vào commit của mình.
- Thêm dependency/plugin ngoài `mssql-jdbc` và compiler/shade đã có.
- Commit file cấu hình IDE, file build, file jar/zip, mật khẩu thật.
