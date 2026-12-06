# Demo Seminar COS141 — Bài 6: Spring Security (Đăng nhập & Phân quyền)

## 1. Môi trường & Thư viện
- **JDK:** Java 21
- **Spring Boot:** 4.2.0
- **CSDL:** MySQL 8.0.30 Laragon
- **Dependencies chính:** `spring-boot-starter-web`, `spring-boot-starter-security`, `spring-boot-starter-data-jpa`, `spring-boot-starter-thymeleaf`, `thymeleaf-extras-springsecurity6`, `spring-boot-starter-validation`, `mysql-connector-j`, `lombok`,`spring-boot-devtools`.

## 2. Hướng dẫn cấu hình & chạy nhanh
1. Mở MySQL và đảm bảo dịch vụ đang chạy trên cổng `3306`.
2. Cập nhật `spring.datasource.username` và `spring.datasource.password` trong `src/main/resources/application.properties` cho đúng với máy của bạn.
3. Chạy ứng dụng bằng IntelliJ IDEA (`Bai6Application.java`) hoặc lệnh Maven:
   ```bash
   mvn spring-boot:run
   ```
4. Khi khởi chạy lần đầu, `DataInitializer.java` tự động tạo 2 vai trò (`ROLE_ADMIN`, `ROLE_USER`), 2 tài khoản demo (mật khẩu đã băm bằng `BCryptPasswordEncoder`) và dữ liệu sản phẩm mẫu.

## 3. Tài khoản demo kiểm thử
| Tài khoản | Mật khẩu demo | Vai trò trong DB | Quyền truy cập |
| :--- | :--- | :--- | :--- |
| `admin` | `demoAdmin@123` | `ROLE_ADMIN` | Xem `/products`, Thêm/Sửa/Xóa `/products/**` |
| `user1` | `demoUser@123` | `ROLE_USER` | Xem `/products`, Đặt hàng `/order`; bị chặn **403** ở `/products/add` |

## 4. Kịch bản kiểm thử đề xuất khi thuyết trình
1. **Chưa đăng nhập:** Mở `http://localhost:8080/products` → tự chuyển hướng về `/login`. Thử nhập sai mật khẩu → báo lỗi xác thực.
2. **Đăng nhập `admin`:** Xem danh sách và thêm sản phẩm mới tại `/products/add` thành công.
3. **Đăng nhập `user1`:** Xem được `/products` (nút Thêm/Sửa/Xóa ẩn trên UI). Gõ trực tiếp `http://localhost:8080/products/add` lên thanh địa chỉ → Server chặn và hiển thị trang **403 Forbidden**.
4. **Kiểm tra DB:** Mở bảng `account` trong MySQL xác nhận cột `password` lưu chuỗi hash BCrypt (`$2a$10$...`).
