package br.com.pedro.screenmatch.models;

import br.com.pedro.screenmatch.calculator.Classification;

public class Episodes implements Classification {

    private int number;
    private String name;
    private String serie;
    private int totalViews;

    //Setter and Getters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getTotalViews() { return totalViews; }

    public void setTotalViews(int totalViews) { this.totalViews = totalViews; }

    @Override
    public int getClassification() {
        if (totalViews > 100){
            return 4;
        } else {
            return 2;
        }
    }
}
