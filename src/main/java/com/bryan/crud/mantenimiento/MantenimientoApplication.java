package com.bryan.crud.mantenimiento;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MantenimientoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MantenimientoApplication.class, args);
		System.out.println("✅ Aplicación MANTENIMIENTO iniciada correctamente.");
		System.out.println("🌐 http://localhost:8080");
	}

}
