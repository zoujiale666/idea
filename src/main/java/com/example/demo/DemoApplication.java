package com.example.demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {

        System.out.println("diyici");
        System.out.println("分支");
        SpringApplication.run(DemoApplication.class, args);
             log.info("普通日记");
             log.warn("警告日记");
             log.error("错误日记s");
    }

}
