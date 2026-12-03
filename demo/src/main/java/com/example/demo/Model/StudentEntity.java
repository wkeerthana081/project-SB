package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity 
public class StudentEntity {
    @Id
    private int id;
    private String studentName;
    private String email;
    private String phone_number;
    private String department;
    private int year;
    private java.sql.Date admission_date;
    private String fees_status;

    public int getId() {
    return id;
    }
    public void setId(int id) {
      this.id = id;
    }
    public String getstudentName() {
      return studentName;
    }
    public void setstudentName(String studentName) {
      this.studentName = studentName;
    }
    public String getEmail(){
      return email;
    }
    public void setEmail(String email){
      this.email = email;
    }
    public String getPhone_number(){
      return phone_number;
    }
    public void setPhone_number(String phone_number){
      this.phone_number = phone_number;
    }
    public String getDepartment() {
      return department;
    }
    public void setDepartment(String department) {
      this.department = department;
    }
    public int getYear(){
      return year;
    }
    public void setYear(int year){
      this.year = year;
    }
    public java.sql.Date getAdmission_date(){
      return admission_date;
    }
    public void setAdmission_date(java.sql.Date admission_date){
      this.admission_date = admission_date;
    }
    public String getFees_status(){
      return fees_status;
    }
    public void setFees_status(String fees_status){
      this.fees_status = fees_status;
    }
    
}
