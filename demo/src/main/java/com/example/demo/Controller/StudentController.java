package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.Model.StudentEntity;
import com.example.demo.Service.StudentService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



import java.util.List;

@RestController
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }
    @PostMapping ("/api/students")
    public StudentEntity addStudent(@RequestBody StudentEntity students){
        return service.addStudent(students);
    }

    @GetMapping ("/api/students")
    public List<StudentEntity> getstud(){
        return service.getallStud();
    }

    @GetMapping ("/api/students/{id}")
    public StudentEntity getStudById(@PathVariable int id){
        return service.getStudById(id);
    }
    @PutMapping ("/api/students/{id}")
    public StudentEntity updateStud(@PathVariable int id, @RequestParam StudentEntity students){
        return service.updatestudById(id, students);
    }

    @DeleteMapping("/api/students/{id}")
    public String deletestud(@PathVariable int id){
        try {
            service.delstudbyId(id);
            return "Deleted succesfully";
        }
        catch (Exception e)
        {
            return "error";
        }
    }

    @GetMapping ("/api/students/department/{id}")
    public StudentEntity getDept(@PathVariable int id){
        return service.getDepartment(id);
    }
}
