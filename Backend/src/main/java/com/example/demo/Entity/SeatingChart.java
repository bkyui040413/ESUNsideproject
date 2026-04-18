package com.example.demo.Entity;

import jakarta.persistence.*;
@Entity
@Table(name = "seatingchart")
public class SeatingChart {
    @Id
    @Column(name = "FLOOR_SEAT_SEQ")
    private Long floorSeatSeq;

    @Column(name = "FLOOR_NO")
    private Integer floorNo;

    @Column(name = "SEAT_NO")
    private Integer seatNo;

    public Long getFloorSeatSeq() { return floorSeatSeq; }
    public void setFloorSeatSeq(Long floorSeatSeq) { this.floorSeatSeq = floorSeatSeq; }

    public Integer getFloorNo() { return floorNo; }
    public void setFloorNo(Integer floorNo) { this.floorNo = floorNo; }

    public Integer getSeatNo() { return seatNo; }
    public void setSeatNo(Integer seatNo) { this.seatNo = seatNo; }
}
