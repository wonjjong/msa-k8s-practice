package com.wonjjong.msak8spractice;

import org.springframework.boot.SpringApplication;

public class TestMsaK8sPracticeApplication {

    public static void main(String[] args) {
        SpringApplication.from(MsaK8sPracticeApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
