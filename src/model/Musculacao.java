package model;

public class Musculacao implements Exercicio {
    private String grupoMuscular;

    public Musculacao(String grupoMuscular){
        this.grupoMuscular=grupoMuscular;

    }

    @Override
    public void realizarTreino(int minutos) {
        double calorias = minutos * 5.5;
        System.out.println("=============== MUSCULAÇÃO ==============");
        System.out.format("Treino focado em %s por %d minutos.\n",grupoMuscular,minutos);
        System.out.format("Total queimado: %.0f calorias!",calorias);
        System.out.println("\n=========================================\n\n");
    }
}
