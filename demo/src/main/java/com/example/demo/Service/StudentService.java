package com.example.demo.Service;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.Model.StudentEntity;
import java.util.List;

@Service
public class StudentService{
    private final StudentDAO dao;
    public StudentService(StudentDAO dao){
        this.dao = dao;
    }
    public StudentEntity addStudent(StudentEntity students){
        return dao.addStudent(students);
    }

    public List<StudentEntity> getallStud(){
        return dao.getAllStudents();
    }

    public StudentEntity getStudById(int id){
        return dao.getStudentById(id);
    }

    public StudentEntity updatestudById(int id, StudentEntity students){
        return dao.updateStudent(id, students);
    }

    public void delstudbyId(int id){
            dao.deleteStudent(id);
    }

    public StudentEntity getDepartment(int id){
        return dao.getDepartment(id);
    }

    public StudentEntity getDept(int id, StudentEntity students){
        return dao.getDepartment(id, students);
    }
}