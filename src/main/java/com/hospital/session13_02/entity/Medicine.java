package com.hospital.session13_02.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "medicines") // Đổi tên bảng theo đúng quy định bệnh viện: chữ thường, số nhiều
public class Medicine {
    @Id // Bắt buộc phải có khóa chính để Hibernate nhận diện từng bản ghi
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL tự tăng id
    private Long id;

    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code; // Mã thuốc
    @Column(name = "name", nullable = false, length = 255)
    private String name; // Tên thuốc

    @Column(name = "unit", nullable = false, length = 100)
    private String unit; // Đơn vị tính

    public Medicine() {
        // Constructor rỗng để JPA/Hibernate khởi tạo object
    }
    public Medicine(String code, String name, String unit) {
        this.code = code;
        this.name = name;
        this.unit = unit;
    }
    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}

