package com.insura.aa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages={"com.insura"})
public class InsuraApplication {

	public static void main(String[] args) {
		SpringApplication.run(InsuraApplication.class, args);
	}

}
