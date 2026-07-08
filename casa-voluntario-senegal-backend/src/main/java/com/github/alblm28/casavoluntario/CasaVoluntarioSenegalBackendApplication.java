package com.github.alblm28.casavoluntario;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CasaVoluntarioSenegalBackendApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(CasaVoluntarioSenegalBackendApplication.class, args);
	}
@Override //metodo implementado q se ejecuta al arrancar
    public void run(String... args) throws Exception {
        System.out.println("iniciado correctamente");
    }
}
