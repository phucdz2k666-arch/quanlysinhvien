package com.example.quanlysinhvien;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repository;

    // Lấy danh sách tất cả sv
    @GetMapping
    public List<Student> getAll() {
        return repository.findAll();
    }

    // Thêm sv mới
    @PostMapping
    public Student addStudent(@RequestBody Student sv) {
        return repository.save(sv);
    }

    // Xóa sv theo id
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Integer id) {
        repository.deleteById(id);
    }
    @GetMapping("/{id}")
    public Student getById(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }
    @PutMapping("/{id}")
    public Student update(@PathVariable Integer id, @RequestBody Student sv) {
        sv.setId(id);
        return repository.save(sv);
    }
}