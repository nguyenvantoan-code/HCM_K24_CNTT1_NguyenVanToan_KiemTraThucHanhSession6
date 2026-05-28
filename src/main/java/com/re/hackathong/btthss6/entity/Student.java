package com.re.hackathong.btthss6.entity;

import jakarta.persistence.*;
import org.springframework.boot.jackson.JacksonComponent;
import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

@Entity
@Table (name = "students")
@JacksonXmlRootElement(localName = "sudent")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private String email;
    private double gpa;
    public Student(){

    }
    public Student(Long id, String fullName, String email, double gpa) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.gpa = gpa;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }



}
