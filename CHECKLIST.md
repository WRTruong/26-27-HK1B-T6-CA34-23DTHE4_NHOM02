# CHECKLIST.md

## Trước khi mở Pull Request

- [ ] Có Issue cho việc này, nhánh đúng mẫu `feature/<MSSV>-issue-<số>-<tên>`.
- [ ] `mvn package` qua, không còn lỗi biên dịch.
- [ ] Commit theo `feat:` / `fix:` / `refactor:` / `docs:`; tên tác giả là `MSSV_HoTen`.
- [ ] Chỉ sửa file trong thư mục mình phụ trách.
- [ ] Không commit `target/`, `*.class`, `*.jar`, `.idea/`, `.vscode/`, `config/db.properties`.
- [ ] Không hard-code IP, cổng, tên máy, token hay tài khoản DB.
- [ ] SQL dùng `PreparedStatement`; không thêm dependency ngoài `mssql-jdbc`.
- [ ] PR có mô tả (làm gì, ảnh hưởng module nào, cách chạy thử, `Closes #<số>`) và ảnh chụp màn hình.
- [ ] Đã tự đọc và hiểu toàn bộ code mình commit, giải thích được khi bị hỏi.

## Trước khi demo

- [ ] Đã tạo database bằng `db/schema.sql` và điền `config/db.properties`.
- [ ] Chạy 3 agent trên một máy ở cổng 9001/9002/9003, monitor thấy đủ 3 dòng.
- [ ] Tắt 1 agent: dòng đó chuyển Offline, 2 agent còn lại vẫn chạy.
- [ ] Bảng `metrics` có bản ghi mới, timestamp khớp với dòng trên giao diện.
- [ ] Đổi vai trò agent/monitor chỉ bằng tham số dòng lệnh, cùng một file jar.
