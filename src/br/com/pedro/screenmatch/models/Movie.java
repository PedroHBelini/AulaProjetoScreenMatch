package br.com.pedro.screenmatch.models;

import br.com.pedro.screenmatch.calculator.Classification;

public class Movie extends Title implements Classification {
    private String director;

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public int getClassification() {
        return (int) obtainTitleAverage() / 2;
    }
}
