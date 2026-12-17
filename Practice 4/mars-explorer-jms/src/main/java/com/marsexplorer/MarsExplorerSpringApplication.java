package com.marsexplorer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jms.annotation.EnableJms;

@SpringBootApplication
@EnableJms
public class MarsExplorerSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(MarsExplorerSpringApplication.class, args);
	}

}
