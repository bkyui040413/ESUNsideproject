package com.example.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Employee")
public class Employee {
    @Id
    @Column(name = "EMP_ID", length = 5)
    private String empId;
    @Column(name = "NAME")
    private String name;
    @Column(name = "EMAIL")
    private String email;

    @Column(name = "FLOOR_SEAT_SEQ")
    private Long floorSeatSeq;

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getFloorSeatSeq() { return floorSeatSeq; }
    public void setFloorSeatSeq(Long floorSeatSeq) { this.floorSeatSeq = floorSeatSeq; }
}