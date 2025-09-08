package br.com.pedro.screenmatch.models;

public class Title {
    private String name;
    private int releaseYear;
    private boolean includedInPlan;
    private double titleRate;
    private int ratingsQuantity;
    private int lenghtInMinutes;

    //Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public void setLenghtInMinutes(int lenghtInMinutes) {
        this.lenghtInMinutes = lenghtInMinutes;
    }

    //Getters
    public String getName() {
        return name;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public int getLenghtInMinutes() {
        return lenghtInMinutes;
    }

    //Obter Quantidade de Notas
    public int obtainRatingsQuantity(){
        return ratingsQuantity;
    }

    //Mostrar informações do filme
    public void showInfo(){
        System.out.println("Nome do filme: " + name);
        System.out.println("Data de lançamento: " + releaseYear);
        System.out.println(includedInPlan);
        System.out.println(titleRate);
        System.out.println(ratingsQuantity);
        System.out.println(lenghtInMinutes);
    }

    //Adicionar notas
    public void ratingTitles(int rating){
        titleRate += rating;
        ratingsQuantity++;
    }

    //Calcular a média das notas
    public double obtainTitleAverage(){
        return titleRate / ratingsQuantity;
    }
}
