package com.example.quanlysinhvien;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String hoten;
    private String mssv;
    private Integer tuoi;
    private String nganh;
    // Constructor rỗng - Spring Boot bắt buộc phải có
    public Student() {}

    // Constructor đầy đủ
    public Student(String hoten, String mssv, Integer tuoi, String nganh) {
        this.hoten = hoten;
        this.mssv = mssv;
        this.tuoi = tuoi;
        this.nganh = nganh;
    }

    public Integer getId() {
        return id;
    }

    public String getHoten() {
        return hoten;
    }

    public String getMssv() {
        return mssv;
    }

    public Integer getTuoi() {
        return tuoi;
    }

    public String getNganh() {
        return nganh;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public void setMssv(String mssv) {
        this.mssv = mssv;
    }

    public void setTuoi(Integer tuoi) {
        this.tuoi = tuoi;
    }

    public void setNganh(String nganh) {
        this.nganh = nganh;
    }
    // getter setter như cũ
}