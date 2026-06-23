package model;

public class Corrida implements Exercicio {
    private double velocidadeMedia;

    public Corrida (double velocidadeMedia){
        this.velocidadeMedia=velocidadeMedia;

    }

    @Override
    public void realizarTreino(int minutos) {
        double calorias = minutos * velocidadeMedia * 1.2;
        System.out.println("\n================ CORRIDA ================");
        System.out.println("Treino de model.Corrida: "+ velocidadeMedia + " km/h");
        System.out.println("Total queimado: "+calorias + " cal");
        System.out.println("=========================================\n\n");

    }
}
