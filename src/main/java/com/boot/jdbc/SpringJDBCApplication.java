package com.boot.jdbc;

import com.boot.jdbc.dao.BikeDao;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringJDBCApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SpringJDBCApplication.class,args);
        BikeDao bikeDao = context.getBean("bikeDao", BikeDao.class);
        bikeDao.getBikes().forEach(System.out::println);
    }
}
