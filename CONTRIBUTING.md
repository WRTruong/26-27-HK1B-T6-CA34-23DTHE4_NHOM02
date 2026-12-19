# CONTRIBUTING.md — Quy tắc làm việc nhóm

Quy tắc đầy đủ nằm ở `Thong_tin_va_Quy_tac/QUY-TAC-REPO-MOI.md` (ngoài repo, tài liệu
nhóm). File này tóm tắt phần cần nhớ hằng ngày.

## 1. Nhánh

- `main` — nhánh chính duy nhất, **được bảo vệ**: cấm push trực tiếp, bắt buộc PR + 1 approve.
- Mỗi Issue 1 nhánh mới từ `main`: `feature/<MSSV>-issue-<số>-<tên_ngắn>`
  (ví dụ `feature/2380603624-issue-8-agent-connection`).
- Sau khi merge: xoá nhánh; việc tiếp theo tạo nhánh mới từ `main`.

## 2. Danh tính khi commit

Đặt **một lần** trên máy mình, ngay sau khi clone, trước commit đầu tiên:

```bash
git config --local user.name "2380603624_NguyenDinhHoa"
git config --local user.email "<email_sinh_vien>"
```

Kiểm tra: `git log -1 --format="%an <%ae>"`. Không commit thay người khác.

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

- Mỗi việc có Issue trước khi code: **1 assignee**, có label và milestone (`Tuần 3`…`Tuần 7`).
- Commit theo Conventional Commits, chỉ 4 loại: `feat:`, `fix:`, `refactor:`, `docs:`.
  Một commit một việc, 30–90 dòng; commit nhỏ nhiều lần, không dồn ngày cuối.
- Không commit `target/`, `*.class`, `*.jar`, `*.zip`, `.idea/`, `.vscode/`,
  `nbproject/`, `build/`, `config/db.properties`, `*.log`.
- PR vào `main`: mô tả làm gì + ảnh hưởng module nào + cách chạy thử + `Closes #<số>`
  + **ảnh chụp màn hình** chứng minh đã chạy.
- **Ít nhất 1 người khác Approve**; không tự approve; Trưởng bấm merge.
- Review chéo cố định: TV1↔TV2, TV3↔TV4.

## 5. Trước khi mở PR

```bash
mvn package        # phải exit 0
```

- Chỉ sửa file trong phần mình phụ trách.
- Không hard-code IP, cổng, tên máy, token, tài khoản DB.
- SQL dùng `PreparedStatement`; không thêm dependency ngoài `mssql-jdbc`.
- Tự đọc hiểu và giải thích được code mình commit.
