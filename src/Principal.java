import br.com.project.moviesmatch.calculos.CalculadoraDeTempo;
import br.com.project.moviesmatch.calculos.FiltroRecomendacao;
import br.com.project.moviesmatch.models.Episodio;
import br.com.project.moviesmatch.models.Movie;
import br.com.project.moviesmatch.models.Serie;

public class Principal {

    public static void main(String[] args) {
        Movie myMovie = new Movie();
        myMovie.setNome("Batman Gotham City");
        myMovie.setAnoDeLancamento(2015);
        myMovie.setDuracaoEmMinutos(180);



        //myMovie.exibeFichaTecnica();
       // myMovie.avaliaFilme(8);
       // myMovie.avaliaFilme(7);
        //myMovie.avaliaFilme(9);

        System.out.println("Total das avaliações: " + myMovie.getTotalDeAvaliacoes());
        //System.out.println(myMovie.somaAvaliacoes);
        //System.out.println(myMovie.pegaMedia());

        Serie smallville = new Serie();
        smallville.setNome("Smallville");
        smallville.setAnoDeLancamento(1980);
        smallville.setEpisodiosPorTemporada(10);
        smallville.setMinutosPorEpisodio(50);
        smallville.setTemporadas(10);
        System.out.println("Duração:" + smallville.getDuracaoEmMinutos());
        smallville.exibeFichaTecnica();

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(myMovie);
        calculadora.inclui(smallville);
        System.out.println(calculadora.getTempoTotal());

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtra(myMovie);

        Episodio episodio = new Episodio();
        episodio.setNumero(1);
        episodio.setSerie(smallville);
        episodio.setTotalVisualizacoes(850);
        filtro.filtra(episodio);


    }
}