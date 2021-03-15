package com.insura;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import net.bytebuddy.asm.Advice.This;

@SpringBootApplication(scanBasePackages = {"com.insura.repos", "com.insura.model", "com.insura.dto","com.insura.config"})
@ComponentScan(basePackages={"com.insura", "com.insura.model", "com.insura.dto"})
@EnableJpaRepositories
public class InsuraApplication implements CommandLineRunner {

	private Logger logger = LoggerFactory.getLogger(this.getClass());
	public static void main(String[] args) {
		SpringApplication.run(InsuraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		logger.info("Application Main Method");
		logger.error("logger Error");
	}

}
