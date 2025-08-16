package com.workflex.codechallenge;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class WorkflexApplication {

    private static final Logger log = LoggerFactory.getLogger(WorkflexApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(WorkflexApplication.class, args);
    }
}
