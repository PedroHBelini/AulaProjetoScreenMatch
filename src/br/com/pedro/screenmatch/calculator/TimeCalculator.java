package br.com.pedro.screenmatch.calculator;

import br.com.pedro.screenmatch.models.Title;

public class TimeCalculator {
    private int totalTime = 0;

    public int getTotalTime() {
        return this.totalTime;
    }

    //Metodos
    //Incluir tempo titulo
    public void include(Title t) {
        System.out.println("Adicionando duração em minutos de "+ t.getName());
        totalTime += t.getLenghtInMinutes();
    }
}
