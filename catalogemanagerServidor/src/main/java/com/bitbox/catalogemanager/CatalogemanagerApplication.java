package com.bitbox.catalogemanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class CatalogemanagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(CatalogemanagerApplication.class, args);
	}

}
