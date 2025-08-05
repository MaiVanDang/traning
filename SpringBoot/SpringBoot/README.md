# 💼 Spring Transaction Management - Demo Project

Dự án này minh họa các khái niệm và tính năng quan trọng của **Spring Transaction Management** bằng các ví dụ thực tế. Mỗi chương tương ứng với một chủ đề cụ thể kèm theo đoạn mã và giải thích hành vi của transaction trong Spring Framework.

---

## 📘 Phần 1 – Giới thiệu Transaction Management

- Cấu hình transaction đơn giản bằng `@Transactional` ở class.
- Hành vi mặc định: nếu có `RuntimeException`, toàn bộ transaction sẽ rollback.
- Transaction sẽ **bắt đầu từ class gọi đầu tiên có @Transactional**.

📂 `chapter1/ClassLevelTransactionDemo.java`

---

## 📘 Phần 2 – @Transactional ở method-level

- Khai báo `@Transactional` trực tiếp tại **method** thay vì class.
- Cho phép **tùy biến rollback** bằng thuộc tính `rollbackFor`, `noRollbackFor`.
- Hành vi có thể khác nhau giữa các method cùng class.

📂 `chapter2/MethodLevelTransactionDemo.java`

---

## 📘 Phần 3 – rollbackOn và noRollbackFor

- Dùng `rollbackFor = Exception.class` để chỉ rõ khi nào nên rollback.
- Dùng `noRollbackFor = RuntimeException.class` để bỏ qua rollback.

🧪 So sánh:
| API             | Ngoại lệ        | Có rollback không?     |
|------------------|------------------|-------------------------|
| `/class-level`   | RuntimeException | ✅ rollback             |
| `/method-level`  | Exception        | ✅ rollback nhờ `rollbackFor` |

📂 `chapter3/RollbackForDemo.java`

---

## 📘 Phần 4 – Checked vs Unchecked Exception

- **Checked Exception** (extends `Exception`): không rollback mặc định.
- **Unchecked Exception** (extends `RuntimeException`): rollback mặc định.
- Có thể tùy chỉnh rollback bằng thuộc tính `rollbackFor`, `noRollbackFor`.

📂 `chapter4/CheckedVsUncheckedDemo.java`

---

## 📘 Phần 5 – Transaction Propagation

- Mức độ lan truyền transaction giữa các service khác nhau.
- Propagation mặc định là `REQUIRED`: inner method tham gia transaction cha.
- Dùng `REQUIRES_NEW`: inner sẽ dùng transaction riêng biệt → tách biệt rollback.

📂 `chapter5/PropagationDemo.java`

---

## 📘 Phần 6 – Transaction Isolation

- Mức độ **cô lập** giữa các transaction cùng lúc.
- Các mức:
   - `READ_UNCOMMITTED`: cho phép dirty read
   - `READ_COMMITTED`: không dirty read
   - `REPEATABLE_READ`: dữ liệu không thay đổi giữa 2 lần đọc
   - `SERIALIZABLE`: ngăn cả phantom read

📂 `chapter6/IsolationDemo.java`

🔬 Hành vi test bằng cách delay 10 giây giữa 2 lần `SELECT`.

---

## 🛠 Công nghệ sử dụng

- Java 17+
- Spring Framework (Core, Tx)
- Spring Context + AOP
- JPA + H2 Database (In-memory)
- Maven hoặc Gradle

---

## 🚀 Chạy thử

```bash
# Nếu dùng Spring Boot:
./mvnw spring-boot:run

# Hoặc dùng context truyền thống:
MainApp.java khởi tạo ApplicationContext và gọi các service test.
📚 Tài liệu tham khảo
Spring Transaction Docs

Baeldung – Spring Transactions

🧠 Tổng kết
Spring Transaction không chỉ là @Transactional — hiểu rõ các mức rollback, propagation, isolation sẽ giúp bạn kiểm soát tốt hơn hành vi dữ liệu trong môi trường đa luồng và phân tán.