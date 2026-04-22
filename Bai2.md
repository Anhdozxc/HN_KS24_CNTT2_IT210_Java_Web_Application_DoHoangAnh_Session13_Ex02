# Bài tập 2 - Ánh xạ thực thể Thuốc (Medicine Entity)

## Phần 1 - Phân tích

### 1) Vì sao Hibernate bắt buộc phải có `@Id`?
- Trong ORM, mỗi object cần ánh xạ tới đúng 1 dòng dữ liệu trong bảng.
- `@Id` dùng để đánh dấu **khóa chính**, giúp Hibernate:
  - Phân biệt object này với object khác.
  - Quản lý vòng đời entity (insert, update, delete).
  - Theo dõi trạng thái trong Persistence Context (cache cấp 1).
- Nếu entity không có `@Id`, Hibernate không biết nhận diện bản ghi nào, nên báo lỗi:
  - `No identifier specified for entity`

### 2) Cách cấu hình tên bảng DB khác tên class Java
- Dùng annotation `@Table(name = "...")` trên class entity.
- Ví dụ:

```java
@Entity
@Table(name = "medicines")
public class Medicine {
    // ...
}
```

- Khi đó class là `Medicine` nhưng bảng trong DB sẽ là `medicines` theo đúng quy định.

## Luồng hoạt động
1. Spring Boot quét class `Medicine` có `@Entity`.
2. Hibernate đọc metadata từ annotation (`@Table`, `@Id`, `@Column`).
3. Hibernate map class này với bảng `medicines`.
4. Khi lưu object `Medicine`, Hibernate sinh SQL tương ứng để thao tác DB.

- Lỗi `No identifier specified for entity` được xử lý bằng cách khai báo khóa chính với `@Id`.

