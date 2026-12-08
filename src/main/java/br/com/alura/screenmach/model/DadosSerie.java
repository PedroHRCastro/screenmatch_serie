package br.com.alura.screenmach.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


//alias é apelido, ou seja oq eu escrevo no alias é como é passado no json, e na frente como vou utilizar no codigo
//o porperty tem a mesma função porem ao inves dele escrever como o nome da variavel , ele escreve o nome oiginal do json
@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosSerie(@JsonAlias("Title") String titulo,
                         @JsonAlias("totalSeasons") Integer totaltemporadas,
                         @JsonAlias("imdbRating") String avaliacao){
}   
