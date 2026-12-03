package com.example.demo.DAO;

import org.springframework.stereotype.Component;
import com.example.demo.Model.StudentEntity;

import com.example.demo.Repository.StudentRepository;
import java.util.List;

@Component
public class StudentDAO {
    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository){
        this.repository = repository;
    }
    
    public StudentEntity addStudent(StudentEntity students){
        return repository.save(students);
    }

    public List<StudentEntity> getAllStudents(){
        return repository.findAll();
    }

    public StudentEntity getStudentById(int id){
        return repository.findById(id).get();
    }

    public StudentEntity updateStudent(int id, StudentEntity students){

        StudentEntity oldData = repository.findById(id).orElseThrow();
        //getter setters
        oldData.setstudentName(students.getstudentName());
        oldData.setDepartment(students.getDepartment());
        
        return repository.save(oldData);

    }

    public void deleteStudent(int id){
        repository.deleteById(id);
    }

    public StudentEntity getDepartment(int id){
        return repository.findById(id).get();
    }

    public StudentEntity getDepartment(int id, StudentEntity students){
        return repository.save(students);
    }

}
