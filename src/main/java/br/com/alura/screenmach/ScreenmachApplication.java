 package br.com.alura.screenmach;

import br.com.alura.screenmach.model.DadosSerie;
import br.com.alura.screenmach.model.DadosTemporada;
import br.com.alura.screenmach.service.ConsumoAPI;
import br.com.alura.screenmach.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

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

        List<DadosTemporada> temporadas = new ArrayList<>();


		for (int i = 1; i <=dadosSerie.totaltemporadas(); i++){

			var jsonTemporada = consumoAPI.obterDados("http://www.omdbapi.com/?t=gilmore+girls&Season=" + i + "&apikey=b3d5d83d");
			DadosTemporada dadosTemporada = conversor.obterDados(jsonTemporada, DadosTemporada.class);
			temporadas.add(dadosTemporada);

		}
		temporadas.forEach(System.out::println);
	}

}
