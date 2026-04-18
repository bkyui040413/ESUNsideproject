package com.example.demo.Service;

import com.example.demo.Repository.EmployeeRepository;
import com.example.demo.Repository.SeatingChartRepository;
import com.example.demo.Entity.Employee;
import com.example.demo.Entity.SeatingChart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SeatService {

    @Autowired
    private EmployeeRepository empRepo;

    @Autowired
    private SeatingChartRepository seatRepo;

    public List<Map<String, Object>> getAllSeatStatus() {
        List<SeatingChart> allSeats = seatRepo.findAll();
        List<Employee> allEmps = empRepo.findAll();

        Map<Long, String> seatToEmpMap = allEmps.stream()
            .filter(e -> e.getFloorSeatSeq() != null)
            .collect(Collectors.toMap(Employee::getFloorSeatSeq, Employee::getEmpId));

        return allSeats.stream().map(seat -> {
            Map<String, Object> map = new HashMap<>();
            map.put("floorSeatSeq", seat.getFloorSeatSeq());
            map.put("floorNo", seat.getFloorNo());
            map.put("seatNo", seat.getSeatNo());
            map.put("empId", seatToEmpMap.getOrDefault(seat.getFloorSeatSeq(), ""));
            return map;
        }).collect(Collectors.toList());
    }

    @Transactional
    public void swapSeat(String empId, Long newSeq) {
        empRepo.findById(empId).ifPresent(emp -> {
            emp.setFloorSeatSeq(newSeq);
            empRepo.save(emp);
        });
    }

    public List<String> getAllEmployeeIds() {
        return empRepo.findAllEmpIds();
    }

    @Transactional
    public void clearSeat(Long seatSeq) {
        empRepo.findByFloorSeatSeq(seatSeq).ifPresent(emp -> {
            emp.setFloorSeatSeq(null);
            empRepo.save(emp);
        });
    }
}
