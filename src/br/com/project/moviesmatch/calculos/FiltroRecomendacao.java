package br.com.project.moviesmatch.calculos;

public class FiltroRecomendacao {
    private  String recomendacao;

    public void filtra(Classificavel classificavel){
        if (classificavel.getClassificacao()>=4){
            System.out.println("Está entre os melhores atualmente");
        } else if (classificavel.getClassificacao()>=2) {
            System.out.println("Bem avaliado atualmente");


        }else {
            System.out.println("Vale a pena assistir!");
        }
    }
}
