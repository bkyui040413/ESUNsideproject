package com.example.demo.Repository;

import com.example.demo.Entity.SeatingChart;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface SeatingChartRepository extends JpaRepository<SeatingChart, Integer> {

}