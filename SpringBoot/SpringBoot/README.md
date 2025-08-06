# 🌿 Thymeleaf Demo with Spring Boot

> Một project demo toàn diện về việc tích hợp Thymeleaf với Spring Boot, tập trung vào form handling, validation và template reusability.

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://openjdk.org/projects/jdk/17/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.x-blue.svg)](https://www.thymeleaf.org/)

---

## ✨ Tổng quan

Dự án này minh họa cách sử dụng Thymeleaf template engine với Spring Boot để xây dựng các tính năng web cơ bản:

- 📝 **Form binding** - Liên kết dữ liệu 2 chiều với DTO
- ✅ **Server-side validation** - Xác thực dữ liệu backend
- 🚨 **Error handling** - Hiển thị thông báo lỗi người dùng
- 🧩 **Template fragments** - Tái sử dụng HTML layout
- 🎨 **CSS styling** - Giao diện đơn giản nhưng đẹp mắt

---

## 🚀 Hướng dẫn cài đặt

### Yêu cầu hệ thống
```
☕ Java 17 trở lên
📦 Maven 3.8+
🖥️ IDE (IntelliJ IDEA, VSCode, Eclipse)
```

### Các bước chạy project

1. **Clone hoặc tải project về máy**
   ```bash
   git clone <repository-url>
   cd thymeleaf-demo
   ```

2. **Build project với Maven**
   ```bash
   ./mvnw clean install
   ```

3. **Chạy ứng dụng**
   ```bash
   ./mvnw spring-boot:run
   ```

   *Hoặc chạy trực tiếp file `ThymeleafDemoApplication.java` từ IDE*

4. **Truy cập ứng dụng**
   ```
   🌐 http://localhost:8080/register
   ```

---

## 🏗️ Cấu trúc project

```
com.practice/
├── 🎮 controller/
│   └── UserController.java          # REST Controller xử lý form
├── 📊 dto/
│   └── UserDTO.java                 # Data Transfer Object + Validation
├── 🚀 ThymeleafDemoApplication.java # Main application class
├── 📄 templates/
│   ├── register.html                # Form đăng ký
│   ├── success.html                 # Trang thành công
│   └── fragments/
│       └── layout.html              # Layout chung
├── 🎨 static/css/
│   └── style.css                    # CSS styling
├── ⚙️ application.properties        # Cấu hình ứng dụng
├── 📋 pom.xml                       # Maven dependencies
└── 📖 README.md                     # Tài liệu này
```

---

## 🛠️ Tính năng chi tiết

| 🔧 Tính năng | 💻 Công nghệ | 📝 Mô tả |
|-------------|-------------|----------|
| **Form Binding** | `th:object`, `th:field`, `@ModelAttribute` | Liên kết form HTML với Java objects |
| **Backend Validation** | `@Valid`, `BindingResult`, Jakarta Validation | Xác thực dữ liệu phía server |
| **Error Display** | `th:errors`, `th:if`, `#fields.hasErrors()` | Hiển thị lỗi validation cho user |
| **Template Fragments** | `th:fragment`, `th:insert`, `th:replace` | Tái sử dụng layout, tránh code duplicate |
| **Dynamic URLs** | `@{...}`, path variables, query params | Tạo URLs động và type-safe |
| **Responsive UI** | CSS3, `th:errorclass` | Giao diện thân thiện, responsive |

---

## 📱 Demo screenshots

### Form đăng ký
```
┌─────────────────────────────────┐
│  📝 User Registration Form      │
├─────────────────────────────────┤
│  Name: [________________]       │
│  Email: [_______________]       │
│  Age: [___]                     │
│                                 │
│  [ Submit ] [ Reset ]           │
└─────────────────────────────────┘
```

### Hiển thị lỗi validation
```
┌─────────────────────────────────┐
│  📝 User Registration Form      │
├─────────────────────────────────┤
│  Name: [________________]       │
│  ⚠️  Name is required           │
│                                 │
│  Email: [invalid-email____]     │
│  ⚠️  Please enter valid email   │
│                                 │
│  Age: [-5__]                    │
│  ⚠️  Age must be between 1-120  │
└─────────────────────────────────┘
```

---

## 🔍 Code examples

### Controller handling
```java
@PostMapping("/register")
public String registerUser(@Valid @ModelAttribute UserDTO user, 
                          BindingResult result, Model model) {
    if (result.hasErrors()) {
        return "register";
    }
    // Process successful registration
    return "redirect:/success";
}
```

### Thymeleaf template
```html
<form th:object="${user}" method="post">
    <input type="text" th:field="*{name}" 
           th:errorclass="error" />
    <span th:if="${#fields.hasErrors('name')}" 
          th:errors="*{name}" class="error-message"></span>
</form>
```

---

## 🎯 Điểm mạnh của Thymeleaf

- ✅ **Natural templating** - HTML templates có thể mở trực tiếp trên browser
- ✅ **Strong Spring integration** - Tích hợp mượt mà với Spring ecosystem
- ✅ **Server-side rendering** - SEO friendly, fast initial load
- ✅ **Type-safe** - Compile-time checking cho expressions
- ✅ **Extensible** - Custom dialects và processors

---

## 🔗 Tài liệu tham khao

- 📚 [Thymeleaf Documentation](https://www.thymeleaf.org/documentation.html)
- 📚 [Spring Boot Thymeleaf Guide](https://spring.io/guides/gs/serving-web-content/)
- 📚 [Jakarta Validation Specification](https://jakarta.ee/specifications/validation/)

---

## 🤝 Đóng góp

Dự án mở cho mọi đóng góp! Nếu bạn có ý tưởng cải tiến:

1. 🍴 Fork repository
2. 🌿 Tạo feature branch (`git checkout -b feature/amazing-feature`)
3. 💾 Commit changes (`git commit -m 'Add amazing feature'`)
4. 📤 Push to branch (`git push origin feature/amazing-feature`)
5. 🔄 Tạo Pull Request

---

## 📜 License

Dự án sử dụng MIT License. Xem file `LICENSE` để biết thêm chi tiết.

---

## 👨‍💻 Tác giả

**Spring Boot Learning Project** - 2025

💌 Liên hệ: [dangmaivan24@example.com](mailto:your-email@example.com)

---

<div align="center">

**⭐ Nếu project hữu ích, hãy cho một star! ⭐**

Made with ❤️ and ☕ in Vietnam 🇻🇳

</div>