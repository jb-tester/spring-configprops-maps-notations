package com.mytests.spring.springconfigpropsmapsnotations;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(MyProperties.class)
public class SpringConfigpropsMapsNotationsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringConfigpropsMapsNotationsApplication.class, args);
    }

}
