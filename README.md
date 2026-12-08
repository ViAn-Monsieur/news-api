# 📰 News API

Backend RESTful API cho hệ thống quản lý tin tức, xây dựng bằng **Java Spring Boot**.

---

## 🛠️ Công nghệ sử dụng

| Công nghệ               | Phiên bản | Mô tả                   |
| ----------------------- | --------- | ----------------------- |
| Java                    | 21        | Ngôn ngữ lập trình      |
| Spring Boot             | 4.1.2     | Framework backend       |
| Spring Security         | 6.x       | Xác thực & phân quyền   |
| Spring Data JPA         | -         | Tương tác cơ sở dữ liệu |
| MySQL                   | 8.0       | Cơ sở dữ liệu           |
| JWT (Nimbus JOSE)       | -         | Token xác thực          |
| Lombok                  | -         | Giảm boilerplate code   |
| MapStruct               | 1.6.3     | Mapping DTO ↔ Entity    |
| Docker & Docker Compose | -         | Môi trường chạy MySQL   |
| Maven                   | -         | Build tool              |

---

## 📁 Cấu trúc dự án.

```
news-api/
├── src/main/java/com/example/newsapi/
│   ├── NewsApiApplication.java          # Điểm khởi động ứng dụng
│   ├── common/
│   │   ├── enums/
│   │   │   └── Role.java                # Enum: USER, ADMIN
│   │   ├── exception/
│   │   │   ├── AppException.java        # Custom exception
│   │   │   ├── ErrorCode.java           # Mã lỗi toàn cục
│   │   │   └── GlobalExceptionHandler.java  # Xử lý lỗi tập trung
│   │   ├── mapper/
│   │   │   ├── UserMapper.java          # MapStruct: User ↔ DTO
│   │   │   └── NewsMapper.java          # MapStruct: News ↔ DTO
│   │   ├── resquest/
│   │   │   ├── UserCreationRequest.java
│   │   │   ├── UserUpdateRequest.java
│   │   │   ├── AuthenticationRequest.java
│   │   │   └── NewsRequest.java
│   │   └── response/
│   │       ├── ApiResponse.java         # Wrapper response chuẩn
│   │       ├── UserRespone.java
│   │       ├── AuthenticationReponse.java
│   │       └── NewsResponse.java
│   ├── config/
│   │   ├── ApplicationInitConfig.java   # Tạo tài khoản admin mặc định
│   │   └── SecurityConfig.java          # Cấu hình Spring Security + JWT
│   └── features/
│       ├── Auth/                        # Đăng nhập, introspect token
│       ├── user/                        # Quản lý người dùng
│       ├── news/                        # Quản lý tin tức
│       └── file/                        # Upload / xóa file
├── src/main/resources/
│   └── application.properties           # Cấu hình ứng dụng
├── .env                                 # Biến môi trường (không commit)
├── docker-compose.yml                   # Chạy MySQL bằng Docker
└── pom.xml                              # Maven dependencies
```

---

## ⚙️ Cấu hình môi trường

### File `.env`

```env
MYSQL_DATABASE=news_db
MYSQL_USER=news_user
MYSQL_PASSWORD=NewsDb_StrongPassword_2026
MYSQL_ROOT_PASSWORD=Root_StrongPassword_2026
MYSQL_PORT=3306
JWT_SECRET=your_jwt_secret_key_at_least_32_characters_long
```

> ⚠️ **Không commit file `.env` lên GitHub!** File này đã được thêm vào `.gitignore`.

### Biến môi trường hỗ trợ trong `application.properties`

| Biến             | Mặc định                              | Mô tả                        |
| ---------------- | ------------------------------------- | ---------------------------- |
| `SERVER_PORT`    | `8080`                                | Cổng server                  |
| `DB_URL`         | `jdbc:mysql://localhost:3306/news_db` | URL kết nối DB               |
| `DB_USERNAME`    | `news_user`                           | Username MySQL               |
| `DB_PASSWORD`    | `NewsDb_StrongPassword_2026`          | Password MySQL               |
| `JWT_SECRET`     | _(bắt buộc)_                          | Secret key ký JWT            |
| `JWT_EXPIRATION` | `86400000`                            | Thời gian hết hạn token (ms) |
| `UPLOAD_DIR`     | `uploads`                             | Thư mục lưu file upload      |

---

## 🚀 Hướng dẫn chạy dự án

### Yêu cầu

- Java 21+
- Maven 3.9+
- Docker & Docker Compose

### Bước 1 — Clone dự án

```bash
git clone <repository-url>
cd news-api
```

### Bước 2 — Tạo file `.env`

Tạo file `.env` ở thư mục gốc với nội dung:

```env
MYSQL_DATABASE=news_db
MYSQL_USER=news_user
MYSQL_PASSWORD=NewsDb_StrongPassword_2026
MYSQL_ROOT_PASSWORD=Root_StrongPassword_2026
MYSQL_PORT=3306
JWT_SECRET=7b3cb718f8e8f899f7be52f07a573cf197c022880c18140d842d52e0e6bef21a
```

### Bước 3 — Khởi động MySQL

```bash
docker-compose up -d
```

Kiểm tra MySQL đã chạy:

```bash
docker ps
```

### Bước 4 — Chạy ứng dụng

**Linux / macOS:**

```bash
export JWT_SECRET=7b3cb718f8e8f899f7be52f07a573cf197c022880c18140d842d52e0e6bef21a
./mvnw spring-boot:run
```

**Windows (PowerShell):**

```powershell
$env:JWT_SECRET="7b3cb718f8e8f899f7be52f07a573cf197c022880c18140d842d52e0e6bef21a"
.\mvnw.cmd spring-boot:run
```

Ứng dụng khởi động tại: `http://localhost:8080/api`

> 💡 Lần đầu khởi động, hệ thống tự động tạo tài khoản **admin** với mật khẩu `admin`.

---

## 📡 Danh sách API

Base URL: `http://localhost:8080/api`

### 🔓 Auth (Không cần đăng nhập)

#### Đăng ký tài khoản

```http
POST /api/users
Content-Type: application/json

{
  "username": "johndoe",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe"
}
```

#### Đăng nhập

```http
POST /api/auth/log-in
Content-Type: application/json

{
  "username": "admin",
  "password": "admin"
}
```

**Response:**

```json
{
  "code": 1000,
  "result": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "authenticated": true
  }
}
```

#### Kiểm tra token

```http
POST /api/auth/introspect
Content-Type: application/json

{
  "token": "eyJhbGciOiJIUzUxMiJ9..."
}
```

---

### 📰 Tin tức - Public (Không cần đăng nhập)

#### Lấy danh sách tin tức đã đăng

```http
GET /api/public/news?keyword=&category=&page=0&size=10&sortBy=createdAt&sortDir=desc
```

| Query Param | Mặc định     | Mô tả                               |
| ----------- | ------------ | ----------------------------------- |
| `keyword`   | _(tùy chọn)_ | Tìm kiếm theo tiêu đề hoặc nội dung |
| `category`  | _(tùy chọn)_ | Lọc theo danh mục                   |
| `page`      | `0`          | Trang hiện tại                      |
| `size`      | `10`         | Số bản ghi mỗi trang                |
| `sortBy`    | `createdAt`  | Sắp xếp theo field                  |
| `sortDir`   | `desc`       | Chiều sắp xếp (`asc` / `desc`)      |

#### Xem chi tiết tin tức

```http
GET /api/public/news/{id}
```

---

### 🔐 Tin tức - Private (Yêu cầu JWT token + Role ADMIN)

> Thêm header: `Authorization: Bearer <token>`

#### Thêm tin tức

```http
POST /api/admin/news
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "Tiêu đề tin tức",
  "content": "Nội dung chi tiết...",
  "author": "Tác giả",
  "category": "Công nghệ",
  "thumbnailUrl": "https://example.com/image.jpg",
  "status": "PUBLISHED"
}
```

> `status`: `"PUBLISHED"` (đã đăng) hoặc `"DRAFT"` (nháp)

#### Lấy tất cả tin tức (kể cả bản nháp)

```http
GET /api/admin/news?keyword=&category=&status=&page=0&size=10&sortBy=createdAt&sortDir=desc
Authorization: Bearer <token>
```

#### Xem chi tiết (admin)

```http
GET /api/admin/news/{id}
Authorization: Bearer <token>
```

#### Cập nhật tin tức

```http
PUT /api/admin/news/{id}
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "Tiêu đề mới",
  "content": "Nội dung mới...",
  "status": "PUBLISHED"
}
```

#### Xóa tin tức

```http
DELETE /api/admin/news/{id}
Authorization: Bearer <token>
```

---

### 📁 File Upload

#### Upload file

```http
POST /api/files/upload
Authorization: Bearer <token>
Content-Type: multipart/form-data

file=@/path/to/file.jpg
```

**Response:**

```json
{
  "code": 1000,
  "message": "File uploaded successfully",
  "result": {
    "filename": "550e8400-e29b-41d4-a716-446655440000.jpg",
    "originalName": "file.jpg",
    "size": "204800",
    "url": "/api/files/550e8400-e29b-41d4-a716-446655440000.jpg"
  }
}
```

#### Xem / tải file

```http
GET /api/files/{filename}
```

#### Xóa file

```http
DELETE /api/files/{filename}
Authorization: Bearer <token>
```

---

## 📦 Cấu trúc Response chuẩn

Tất cả API trả về định dạng:

```json
{
  "code": 1000,
  "message": "Mô tả kết quả",
  "result": {}
}
```

### Mã lỗi

| Code   | Ý nghĩa                         |
| ------ | ------------------------------- |
| `1000` | Thành công                      |
| `1001` | Khóa thông báo không hợp lệ     |
| `1002` | Người dùng không tồn tại        |
| `1003` | Người dùng đã tồn tại           |
| `1004` | Username phải ít nhất 3 ký tự   |
| `1005` | Password phải ít nhất 8 ký tự   |
| `1006` | Chưa xác thực (Unauthenticated) |
| `1007` | Tin tức không tồn tại           |
| `1008` | Đường dẫn file không hợp lệ     |
| `9999` | Lỗi không xác định              |

---

## 🔐 Phân quyền

| Endpoint                         | Vai trò      |
| -------------------------------- | ------------ |
| `POST /api/users`                | Tất cả       |
| `POST /api/auth/**`              | Tất cả       |
| `GET /api/public/**`             | Tất cả       |
| `GET /api/files/**`              | Tất cả       |
| `POST /api/files/upload`         | Đã đăng nhập |
| `DELETE /api/files/**`           | Đã đăng nhập |
| `/api/admin/**`                  | ADMIN        |
| `/api/users/**` (GET/PUT/DELETE) | Đã đăng nhập |

---

## 🧪 Test nhanh với cURL

```bash
# 1. Đăng nhập lấy token
curl -X POST http://localhost:8080/api/auth/log-in \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin"}'

# 2. Lấy tin tức public
curl http://localhost:8080/api/public/news

# 3. Tạo tin tức (thay <TOKEN> bằng token thực)
curl -X POST http://localhost:8080/api/admin/news \
  -H "Authorization: Bearer <TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"title":"Tin tức mới","content":"Nội dung...","status":"PUBLISHED"}'

# 4. Upload file
curl -X POST http://localhost:8080/api/files/upload \
  -H "Authorization: Bearer <TOKEN>" \
  -F "file=@./image.jpg"
```

---

## 👥 Thành viên nhóm

| Họ tên     | Vai trò           |
| ---------- | ----------------- |
| Trần Vĩ Ân | Backend Developer |
| Lê Đức Anh | Backend Developer |
