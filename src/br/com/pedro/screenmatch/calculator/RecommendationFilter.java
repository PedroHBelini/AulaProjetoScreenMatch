package br.com.pedro.screenmatch.calculator;

import br.com.pedro.screenmatch.models.Title;

public class RecommendationFilter {

    private String recommendation;

    public void filter(Classification classification){
        if (classification.getClassification() >= 4){
            System.out.println("Está entre os preferidos do momento");
        } else if (classification.getClassification() >= 2) {
            System.out.println("Muito bem avaliado no momento");
        } else {
            System.out.println("Adicione a 'Assistir depois'");
        }
    }
}
