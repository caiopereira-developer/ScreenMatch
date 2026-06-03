import br.com.project.moviesmatch.calculos.CalculadoraDeTempo;
import br.com.project.moviesmatch.calculos.FiltroRecomendacao;
import br.com.project.moviesmatch.models.Episodio;
import br.com.project.moviesmatch.models.Movie;
import br.com.project.moviesmatch.models.Serie;

import java.util.ArrayList;

public class Principal {

    public static void main(String[] args) {
        var batman = new Movie("Batman Gotham City");
        batman.setAnoDeLancamento(2015);
        batman.setDuracaoEmMinutos(180);

        var toyStory = new Movie("Toy Story 4");
        toyStory.setAnoDeLancamento(2020);
        toyStory.setDuracaoEmMinutos(110);

        var homemAranha = new Movie("Homem Aranha");
        homemAranha.setDuracaoEmMinutos(200);
        homemAranha.setAnoDeLancamento(2003);
        homemAranha.avaliaFilme(10);

        ArrayList<Movie> listMovie = new ArrayList<>();
        listMovie.add(batman);
        listMovie.add(toyStory);
        listMovie.add(homemAranha);
        System.out.println(listMovie);

        System.out.println("Tamanho da lista de filmes atualmente: " + listMovie.size());
        System.out.println("Nome do primeiro filme: "  + listMovie.get(0).getNome());




        //myMovie.exibeFichaTecnica();
       // myMovie.avaliaFilme(8);
       // myMovie.avaliaFilme(7);
        //myMovie.avaliaFilme(9);

        System.out.println("Total das avaliações: " + batman.getTotalDeAvaliacoes());
        //System.out.println(myMovie.somaAvaliacoes);
        //System.out.println(myMovie.pegaMedia());

        var smallville = new Serie("Smallville");
        smallville.setAnoDeLancamento(1980);
        smallville.setEpisodiosPorTemporada(10);
        smallville.setMinutosPorEpisodio(50);
        smallville.setTemporadas(10);
        System.out.println("Duração:" + smallville.getDuracaoEmMinutos());
        smallville.exibeFichaTecnica();

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(batman);
        calculadora.inclui(smallville);
        calculadora.inclui(toyStory);
        System.out.println(calculadora.getTempoTotal());

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtra(batman);

        Episodio episodio = new Episodio();
        episodio.setNumero(1);
        episodio.setSerie(smallville);
        episodio.setTotalVisualizacoes(850);
        filtro.filtra(episodio);




    }
}