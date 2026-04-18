package com.example.demo.Controller;

import com.example.demo.Service.SeatService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/seats")
@CrossOrigin(origins = "*")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }


    @GetMapping("/status")
    public List<Map<String, Object>> getAllSeatStatus() {
        return seatService.getAllSeatStatus();
    }

    @PostMapping("/update")
    public String update(@RequestBody Map<String, Object> payload) {
        String empId = payload.get("empId").toString();
        Long seatSeq = Long.parseLong(payload.get("seatSeq").toString());
        
        seatService.swapSeat(empId, seatSeq);
        return "OK";
    }

    @PostMapping("/clearSeat")
    public String clearSeat(@RequestBody Map<String, Object> payload) {
        Long seatSeq = Long.parseLong(payload.get("seatSeq").toString());
        
        seatService.clearSeat(seatSeq);
        return "OK";
    }

    @GetMapping("/employees")
    public List<String> getEmployeeIds() {
        return seatService.getAllEmployeeIds();
    }
}
