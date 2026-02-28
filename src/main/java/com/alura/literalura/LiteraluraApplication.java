package com.alura.literalura;

import com.alura.literalura.model.DadosResposta;
import com.alura.literalura.service.ConsumoApi;
import com.alura.literalura.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		var consumoApi = new ConsumoApi();
		var json = consumoApi.obterDados("https://gutendex.com/books/?search=dom%20casmurro");
		var conversor = new ConverteDados();

		DadosResposta dados = conversor.obterDados(json, DadosResposta.class);
		System.out.println("\n--- RESULTADO DA CONVERSÃO ---");
		System.out.println(dados);
	}
}