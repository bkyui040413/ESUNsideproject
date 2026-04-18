package com.example.demo;

import com.example.demo.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    @Autowired
    private EmployeeRepository employeeRepository;

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("-----------------------------------------");
        System.out.println("正在測試資料庫連線...");

        try {
            long count = employeeRepository.count();
            
            System.out.println("連線成功！");
            System.out.println("目前 Employee 資料表中的總筆數為: " + count);
            System.out.println("-----------------------------------------");
        } catch (Exception e) {
            System.err.println("連線失敗！請檢查以下項目：");
            System.err.println("錯誤訊息: " + e.getMessage());
            System.out.println("-----------------------------------------");
        }
    }
}
