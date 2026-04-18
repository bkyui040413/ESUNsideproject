package com.example.demo.Repository;

import com.example.demo.Entity.Employee;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String> {
    Optional<Employee> findByFloorSeatSeq(Long floorSeatSeq);

    @Query("SELECT e.empId FROM Employee e")
    List<String> findAllEmpIds();
}
