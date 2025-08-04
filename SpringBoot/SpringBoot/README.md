# Chương 6 – Bảo mật trong Spring Boot

## 🎯 Mục tiêu học tập
- Nắm vững kiến trúc và cách hoạt động của Spring Security
- Thành thạo việc sử dụng các annotation bảo mật: `@PreAuthorize`, `@PostAuthorize`, `@Secured`, `@RolesAllowed`
- Phân biệt rõ ràng giữa khái niệm `role` và `authority` trong Spring Security
- Triển khai xác thực cơ bản (Basic Authentication) và phân quyền chi tiết
- Thực hành với InMemoryUserDetailsManager để hiểu cơ chế hoạt động

---

## 🔧 Công nghệ và kỹ thuật sử dụng
- **Spring Boot** (không sử dụng Spring Security Starter mặc định)
- **Spring Security Core** - thư viện bảo mật chính
- **SecurityFilterChain** - cấu hình chuỗi bộ lọc bảo mật
- **Role-based và Authority-based Access Control**
- **Method-level Security** với các annotation phân quyền
- **In-Memory Authentication** cho môi trường demo

---

## 📁 Cấu trúc dự án
```
src/main/java/
├── config/
│   └── SecurityConfig.java           # Cấu hình bảo mật chính
├── controller/
│   ├── HomeController.java           # Controller trang chủ
│   ├── AdminController.java          # Controller dành cho admin
│   ├── ProductController.java        # Controller quản lý sản phẩm
│   └── ProfileController.java        # Controller thông tin cá nhân
├── dto/
│   └── UserDto.java                  # Data Transfer Object cho User
├── model/
│   └── Product.java                  # Entity sản phẩm
└── SpringSecurityApplication.java    # Main class
```

---

## ⚙️ Các tính năng đã triển khai

### 1. Cấu hình bảo mật cơ bản với SecurityFilterChain

Thiết lập cấu hình bảo mật toàn diện:

```java
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true, securedEnabled = true, jsr250Enabled = true)
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/public/**", "/login").permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/user/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/products/create").hasAuthority("product:write")
                .requestMatchers("/products").hasAuthority("product:read")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/dashboard")
                .permitAll()
            )
            .httpBasic(Customizer.withDefaults())
            .logout(logout -> logout
                .logoutSuccessUrl("/")
                .permitAll()
            );
        
        return http.build();
    }

    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails admin = User.builder()
            .username("admin")
            .password("{noop}admin123")
            .roles("ADMIN")
            .authorities("product:read", "product:write", "user:read")
            .build();

        UserDetails user = User.builder()
            .username("user")
            .password("{noop}user123")
            .roles("USER")
            .authorities("product:read")
            .build();

        return new InMemoryUserDetailsManager(admin, user);
    }
}
```

### 2. Sử dụng @Secured và @RolesAllowed

Kiểm tra vai trò người dùng một cách đơn giản:

```java
@RestController
@RequestMapping("/admin")
public class AdminController {

    @Secured("ROLE_ADMIN")
    @GetMapping("/dashboard")
    public String adminDashboard() {
        return "Chào mừng đến trang quản trị!";
    }

    @RolesAllowed("ADMIN")  // Không cần tiền tố ROLE_
    @GetMapping("/users")
    public List<String> getAllUsers() {
        return Arrays.asList("admin", "user", "moderator");
    }
}
```

### 3. Annotation @PreAuthorize - Kiểm tra trước khi thực thi

Sử dụng để kiểm tra điều kiện phức tạp trước khi method được thực thi:

```java
@RestController
@RequestMapping("/products")
public class ProductController {

    @PreAuthorize("hasAuthority('product:read')")
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PreAuthorize("hasAuthority('product:write') and hasRole('ADMIN')")
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    @PreAuthorize("hasRole('ADMIN') or (hasRole('USER') and #product.createdBy == authentication.name)")
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }
}
```

### 4. Annotation @PostAuthorize - Kiểm tra sau khi thực thi

Kiểm tra quyền truy cập dựa trên kết quả trả về của method:

```java
@RestController
@RequestMapping("/profile")
public class ProfileController {

    @PostAuthorize("returnObject.username == authentication.name or hasRole('ADMIN')")
    @GetMapping("/{username}")
    public UserDto getUserProfile(@PathVariable String username) {
        return userService.findByUsername(username);
    }

    @PostAuthorize("returnObject.stream().allMatch(user -> user.department == authentication.principal.department)")
    @GetMapping("/department")
    public List<UserDto> getDepartmentUsers() {
        return userService.getUsersByDepartment();
    }
}
```

### 5. Kết hợp nhiều điều kiện bảo mật

```java
@PreAuthorize("hasRole('MANAGER') and #request.department == authentication.principal.department")
@PostAuthorize("returnObject.salary <= 100000 or hasRole('HR')")
@GetMapping("/employee/{id}")
public EmployeeDto getEmployee(@PathVariable Long id, HttpServletRequest request) {
    return employeeService.getById(id);
}
```

---

## 🧪 Kiểm thử và xác thực

### Sử dụng Postman để test các endpoint:

1. **Endpoint công khai** (`/` hoặc `/public/**`):
    - Không cần xác thực
    - Trả về 200 OK

2. **Endpoint Admin** (`/admin/**`):
    - Basic Auth: `admin:admin123`
    - Chỉ user có ROLE_ADMIN mới truy cập được

3. **Endpoint Products**:
    - GET `/products`: Cần authority `product:read`
    - POST `/products`: Cần authority `product:write` và ROLE_ADMIN

4. **Endpoint Profile**:
    - GET `/profile/{username}`: Chỉ xem được profile của chính mình hoặc là ADMIN

### Ví dụ test case:

```bash
# Test không xác thực
curl -X GET http://localhost:8080/

# Test Basic Auth với admin
curl -X GET http://localhost:8080/admin/dashboard \
  -u admin:admin123

# Test với user thường (sẽ bị từ chối)
curl -X GET http://localhost:8080/admin/dashboard \
  -u user:user123

# Test authority-based access
curl -X GET http://localhost:8080/products \
  -u user:user123  # OK vì user có product:read

curl -X POST http://localhost:8080/products \
  -u user:user123  # 403 Forbidden vì user không có product:write
```

---

## 🔐 So sánh chi tiết: Roles vs Authorities

| Khía cạnh | Roles | Authorities |
|-----------|-------|-------------|
| **Định nghĩa** | Nhóm quyền theo vai trò | Quyền cụ thể cho hành động |
| **Tiền tố** | Tự động thêm `ROLE_` | Không có tiền tố |
| **Cách khai báo** | `.roles("ADMIN")` | `.authorities("product:read")` |
| **Cách kiểm tra** | `hasRole("ADMIN")` | `hasAuthority("product:read")` |
| **Phạm vi** | Rộng, theo chức vụ | Hẹp, theo chức năng cụ thể |
| **Ví dụ** | ADMIN, USER, MANAGER | product:read, user:write, report:delete |

### Ví dụ thực tế:

```java
// User với cả role và authority
UserDetails complexUser = User.builder()
    .username("manager")
    .password("{noop}pass123")
    .roles("MANAGER")  // Tự động thành ROLE_MANAGER
    .authorities("product:read", "product:write", "report:read")
    .build();

// Kiểm tra trong annotation
@PreAuthorize("hasRole('MANAGER') and hasAuthority('product:write')")
public Product updateProduct(@RequestBody Product product) {
    // Chỉ manager có quyền sửa sản phẩm mới vào được
}
```

---

## 📊 Các SpEL expressions hữu ích

Spring Security hỗ trợ Spring Expression Language (SpEL) trong các annotation:

```java
// Kiểm tra user hiện tại
@PreAuthorize("authentication.name == 'admin'")

// Kiểm tra thuộc tính của principal
@PreAuthorize("authentication.principal.department == 'IT'")

// Kiểm tra parameter của method
@PreAuthorize("#username == authentication.name")
public void updateUser(String username) { }

// Kiểm tra return value
@PostAuthorize("returnObject.owner == authentication.name")

// Kết hợp nhiều điều kiện
@PreAuthorize("hasRole('ADMIN') or (hasRole('USER') and #id == authentication.principal.id)")
```

---

## 🚨 Lưu ý quan trọng

### 1. Bảo mật đa lớp
- Không chỉ dựa vào method-level security
- Kết hợp với URL-based security
- Validate dữ liệu đầu vào

### 2. Exception Handling
```java
@ControllerAdvice
public class SecurityExceptionHandler {
    
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<String> handleAccessDenied(AccessDeniedException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
            .body("Bạn không có quyền truy cập tài nguyên này");
    }
}
```

### 3. Testing Security
```java
@SpringBootTest
class SecurityTest {
    
    @Test
    @WithMockUser(roles = "ADMIN")
    void testAdminAccess() {
        // Test với user có role ADMIN
    }
    
    @Test
    @WithMockUser(authorities = "product:read")
    void testProductRead() {
        // Test với user có authority product:read
    }
}
```

---

## 📚 Tài liệu tham khảo
- [Spring Security Reference Documentation](https://docs.spring.io/spring-security/reference/)
- [Baeldung - Spring Security Annotations](https://www.baeldung.com/spring-security-method-security)
- [Spring Security SpEL Guide](https://docs.spring.io/spring-security/reference/servlet/authorization/expression-based.html)

---

## 🏁 Tổng kết chương

Sau khi hoàn thành chương này, bạn đã nắm vững:

✅ **Kiến trúc Spring Security** và cách cấu hình SecurityFilterChain  
✅ **Method-level Security** với đầy đủ các annotation phân quyền  
✅ **Sự khác biệt** giữa role và authority và cách áp dụng phù hợp  
✅ **Xác thực và phân quyền** từ cơ bản đến nâng cao  
✅ **Testing và debugging** các vấn đề bảo mật

Chương tiếp theo sẽ tìm hiểu về **JWT Authentication** và **OAuth2 Integration** để xây dựng hệ thống bảo mật hiện đại và scalable hơn.