package br.com.project.moviesmatch.models;

import br.com.project.moviesmatch.calculos.Classificavel;

public class Movie extends Titulo implements Classificavel {

    private String diretor;

    public Movie(String nome) {
        this.setNome(nome);
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    @Override
    public int getClassificacao() {
        return (int) pegaMedia()/2;
    }

    @Override
    public String toString() {
        return "Filme: " + this.getNome() + "(" + this.getAnoDeLancamento()+ ")";
    }
}