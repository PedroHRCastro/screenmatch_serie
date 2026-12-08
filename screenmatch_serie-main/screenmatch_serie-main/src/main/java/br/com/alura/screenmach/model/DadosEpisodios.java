package java.br.com.alura.screenmach.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DadosEpisodios(@JsonAlias ("Title") String titulo,
                             @JsonAlias ("Episode")Integer numeroEp,
                             @JsonAlias ("imdbRating")String avaliacao,
                             @JsonAlias ("Released")String dataLancamento) {
}
