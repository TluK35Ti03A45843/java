# 🛒 Hệ Thống Quản Lý Bán Hàng E-Commerce (Spring Boot & React)

Một **ứng dụng web thương mại điện tử hoàn chỉnh** cho phép **khách hàng mua sắm trực tuyến** và **quản trị viên quản lý toàn bộ hệ thống**, từ sản phẩm, đơn hàng đến báo cáo doanh thu.

---

## 🌟 Tính Năng Chính

### 🛡️ Dành cho Quản trị viên (Admin Dashboard)

* **Quản lý Danh mục & Sản phẩm**
  Thêm, sửa, xóa danh mục và sản phẩm với đầy đủ thông tin: tên, giá, mô tả, hình ảnh.

* **Quản lý Đơn hàng**
  Theo dõi toàn bộ đơn hàng trong hệ thống và cập nhật trạng thái:
  `Chờ xử lý` → `Đã xác nhận`→ `đang giao hàng` → `Đã giao` / `Hủy`.

* **Thống kê Doanh thu**
  Hiển thị biểu đồ cột trực quan theo **tuần** và **tháng** bằng **Recharts**.

* **Xuất báo cáo Excel**
  Xuất dữ liệu đơn hàng và doanh thu ra file **Excel** với định dạng tiền tệ chuyên nghiệp.

---

### 🛍️ Dành cho Khách hàng (User Interface)

* **Mua sắm trực quan**
  Xem danh sách sản phẩm, tìm kiếm theo tên và lọc theo khoảng giá.

* **Chi tiết sản phẩm**
  Xem đầy đủ thông tin mô tả chi tiết của từng sản phẩm.

* **Giỏ hàng**
  Thêm / xoá sản phẩm, tăng giảm số lượng và tự động tính tổng tiền.

* **Đặt hàng & Thanh toán**
  Quy trình đặt hàng đơn giản với thông tin giao hàng rõ ràng.

* **Lịch sử đơn hàng**
  Theo dõi trạng thái đơn hàng cá nhân theo thời gian thực.

---

## 🛠️ Công Nghệ Sử Dụng

| Thành phần   | Công nghệ                                         |
| ------------ | ------------------------------------------------- |
| **Backend**  | Java 17+, Spring Boot, Spring Data JPA, Hibernate |
| **Frontend** | ReactJS, Ant Design, Axios, Recharts              |
| **Tools**    | ExcelJS, FileSaver, Moment.js, Lombok, Maven      |
| **Database** | MySQL (XAMPP)                                     |

---

## 📂 Cấu Trúc Dự Án

### Backend (Java Spring Boot)

```
backend/
 ├── entity/        # Định nghĩa các bảng Database (Product, Category, Order, User...)
 ├── dto/           # DTO tối ưu dữ liệu API và tránh vòng lặp JSON
 ├── repository/    # Interface truy vấn dữ liệu (bao gồm Native Query cho thống kê)
 ├── controller/    # Xử lý logic và API Endpoints
 └── service/       # Xử lý nghiệp vụ (Business Logic)
```

### Frontend (ReactJS)

```
frontend/
 ├── pages/         # Các trang giao diện (HomePage, ProductDetail, CartPage, MyOrders, AdminDashboard...)
 ├── components/    # Component dùng chung (RevenueChart, CategoryManager...)
 └── services/      # Gọi API backend (Axios)
```

---

## 🚀 Hướng Dẫn Cài Đặt

### 1️⃣ Cấu hình Backend

1. Mở **XAMPP** và khởi động **MySQL**.
2. Tạo database mới:

   ```sql
   CREATE DATABASE sales_management;
   ```
3. Mở dự án bằng **IntelliJ IDEA** hoặc **NetBeans**.
4. Cập nhật file `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sales_management
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
```

5. Chạy ứng dụng **Spring Boot** (`Run Project`).

---

### 2️⃣ Cấu hình Frontend

1. Di chuyển vào thư mục frontend:

```bash
cd frontend
```

2. Cài đặt các thư viện cần thiết:

```bash
npm install antd axios react-router-dom recharts exceljs file-saver moment
```

3. Khởi động ứng dụng React:

```bash
npm start
```

---


