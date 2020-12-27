package com.insura;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"com.insura.repos", "com.insura.model", "com.insura.config"})
@ComponentScan(basePackages={"com.insura", "com.insura.model"})
@EnableJpaRepositories
public class InsuraApplication {

	public static void main(String[] args) {
		SpringApplication.run(InsuraApplication.class, args);
	}

}
