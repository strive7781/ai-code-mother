package com.yupi.yuaicodemotherbackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.yupi.yuaicodemotherbackend.mapper")
public class YuAiCodeMotherBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(YuAiCodeMotherBackendApplication.class, args);
    }

}
