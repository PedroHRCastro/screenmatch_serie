 package br.com.alura.screenmach;

import br.com.alura.screenmach.model.DadosSerie;
import br.com.alura.screenmach.model.DadosTemporada;
import br.com.alura.screenmach.service.ConsumoAPI;
import br.com.alura.screenmach.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmachApplication implements CommandLineRunner {


	public static void main(String[] args) {

		SpringApplication.run(ScreenmachApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		ConsumoAPI consumoAPI =  new ConsumoAPI();
		var jsonSerie = consumoAPI.obterDados("http://www.omdbapi.com/?t=gilmore+girls&apikey=b3d5d83d");
		System.out.println(jsonSerie);
		ConverteDados conversor = new ConverteDados();
		DadosSerie dadosSerie = conversor.obterDados(jsonSerie, DadosSerie.class);
		System.out.println(dadosSerie);

		var jsonTemporada = consumoAPI.obterDados("http://www.omdbapi.com/?t=gilmore+girls&Season=1&apikey=b3d5d83d");
		System.out.println(jsonTemporada);
		DadosTemporada dadosTemporada = conversor.obterDados(jsonTemporada, DadosTemporada.class);
		System.out.println(dadosTemporada);
	}
}
