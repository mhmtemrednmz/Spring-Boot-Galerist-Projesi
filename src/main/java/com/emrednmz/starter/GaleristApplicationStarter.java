package com.emrednmz.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@ComponentScan(basePackages = {"com.emrednmz"})
@EntityScan(basePackages = {"com.emrednmz"})
@EnableJpaRepositories(basePackages = {"com.emrednmz"})
@SpringBootApplication
public class GaleristApplicationStarter {

	public static void main(String[] args) {
		SpringApplication.run(GaleristApplicationStarter.class, args);
	}

}
