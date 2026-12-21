# CONTRIBUTING.md — Quy tắc làm việc nhóm

Quy tắc đầy đủ nằm ở `docs/QUY-TAC-REPO-MOI.md` (phân công: `docs/PHAN-CONG-4-THANH-VIEN.md`,
kế hoạch: `docs/KE-HOACH-NGAY-VA-TUAN-4-THANH-VIEN.md`, mục tiêu: `docs/MUC-TIEU-DO-AN.md`).
File này tóm tắt phần cần nhớ hằng ngày.

## 0. Bắt đầu cho thành viên mới (làm một lần sau khi clone)

1. Clone repo (cần đã Accept lời mời collaborator):

   ```bash
   git clone https://github.com/WRTruong/26-27-HK1B-T6-CA34-23DTHE4_NHOM02.git
   cd 26-27-HK1B-T6-CA34-23DTHE4_NHOM02
   ```

2. Đặt danh tính commit (xem mục 2) — cấu hình một lần trên máy cá nhân:

   ```bash
   git config --global user.name "<MSSV>_<HoVaTen>"
   git config --global user.email "<email_sinh_vien>"
   ```

3. Kiểm tra lại `git config --global user.name` và `git config --global user.email`.
   Nếu chưa đúng `MSSV_HoTen` thì **không commit** — sửa ngay.
4. Nhận việc: mở tab **Issues** → **Assigned to me**, đọc mô tả + label + milestone.
   Mỗi Issue chỉ có 1 assignee; không tự nhận việc của người khác.
5. Tạo nhánh mới từ `main`:

   ```bash
   git switch main && git pull --ff-only origin main
   git switch -c feature/<MSSV>-issue-<số>-<tên_ngắn>
   ```

6. Làm đúng việc trong Issue; commit nhỏ nhiều lần (`feat:`, `fix:`, `refactor:`,
   `docs:`); chạy `mvn package` trước khi push.
7. Push nhánh và mở PR:

   ```bash
   git push -u origin feature/<MSSV>-issue-<số>-<tên_ngắn>
   ```

   Trên GitHub chọn **Compare & pull request** (base `main`), mô tả làm gì + cách chạy thử
   + `Closes #<số>` + ảnh chụp màn hình.
8. Chờ người review chéo để lại **nhận xét** rồi bấm **Approve** (TV1↔TV2, TV3↔TV4); không tự approve.
   Trưởng là người bấm **merge** (Rebase and merge hoặc Create a merge commit;
   không dùng Squash and merge).
9. Sau khi merge: xoá nhánh, về `main` lấy code mới:

   ```bash
   git switch main && git pull --ff-only origin main
   ```


## 1. Nhánh

- `main` — nhánh chính duy nhất, **được bảo vệ**: cấm push trực tiếp, bắt buộc PR + 1 người khác nhận xét và approve.
- Mỗi Issue 1 nhánh mới từ `main`: `feature/<MSSV>-issue-<số>-<tên_ngắn>`
  (ví dụ `feature/2380603624-issue-8-agent-connection`).
- Sau khi merge: xoá nhánh; việc tiếp theo tạo nhánh mới từ `main`.

## 2. Danh tính khi commit

Đặt **một lần** trên máy cá nhân (`--global`, áp dụng cho mọi repo trên máy), ngay sau khi clone, trước commit đầu tiên:

```bash
git config --global user.name "2380603624_NguyenDinhHoa"
git config --global user.email "<email_sinh_vien>"
```

Kiểm tra: `git log -1 --format="%an <%ae>"` hoặc `git config --global user.name`. Không commit thay người khác.

## 3. Ai sở hữu phần nào

| Người | Phần | Thư mục / file |
|---|---|---|
| TV1 — Nguyễn Văn Trưởng (`2380602416`) | Trưởng nhóm, giao thức, agent | `protocol/`, `agent/`, `PROTOCOL.md` |
| TV2 — Nguyễn Đình Hoà (`2380603624`) | Monitor core | `monitor/core/`, `Main.java` |
| TV3 — Nguyễn Ngọc Đông Nghi (`2380601432`) | Giao diện | `monitor/ui/` |
| TV4 — Hồ Thúy Phượng (`2380601796`) | Lưu trữ, cấu hình, QA, đóng gói | `config/`, `db/`, `monitor/storage/`, `README.md`, `CHECKLIST.md` |

Không commit vào thư mục người khác. File dùng chung (`pom.xml`, `.gitignore`,
`agents.txt`): mở Issue riêng, ghi rõ lý do, chủ sở hữu review.

## 4. Issue, commit, PR

- Mỗi việc có Issue trước khi code: **1 assignee**, có label và milestone (`Tuần 6`…`Tuần 8`, Issue #5–#14).
- Commit theo Conventional Commits, chỉ 4 loại: `feat:`, `fix:`, `refactor:`, `docs:`.
  Một commit một việc, 30–90 dòng; commit nhỏ nhiều lần, không dồn ngày cuối.
- Không commit `target/`, `*.class`, `*.jar`, `*.zip`, `.idea/`, `.vscode/`,
  `nbproject/`, `build/`, `config/db.properties`, `*.log`.
- PR vào `main`: mô tả làm gì + ảnh hưởng module nào + cách chạy thử + `Closes #<số>`
  + **ảnh chụp màn hình** chứng minh đã chạy.
- **Ít nhất 1 người khác review: để lại nhận xét, sau đó bấm Approve**; không tự approve; Trưởng bấm merge.
- Review chéo cố định: TV1↔TV2, TV3↔TV4.

## 5. Trước khi mở PR

```bash
mvn package        # phải exit 0
```

- Chỉ sửa file trong phần mình phụ trách.
- Không hard-code IP, cổng, tên máy, token, tài khoản DB.
- SQL dùng `PreparedStatement`; không thêm dependency ngoài `mssql-jdbc`.
- Tự đọc hiểu và giải thích được code mình commit.
