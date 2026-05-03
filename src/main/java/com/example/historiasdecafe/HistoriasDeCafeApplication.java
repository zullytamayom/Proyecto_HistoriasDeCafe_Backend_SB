package com.example.historiasdecafe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})//se pone el exclude para probar sin db
public class HistoriasDeCafeApplication {

	public static void main(String[] args) {
		SpringApplication.run(HistoriasDeCafeApplication.class, args);
	}

}
