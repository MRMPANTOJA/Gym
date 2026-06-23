package main;

import model.Corrida;
import model.Exercicio;
import model.Musculacao;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Exercicio> rotinaDoDia = new ArrayList<Exercicio>();
        Corrida corrida = new Corrida(12.0);
        Musculacao musculacao = new Musculacao("Biceps");
        rotinaDoDia.add(corrida);
        rotinaDoDia.add(musculacao);
        for (Exercicio exercicio : rotinaDoDia){
            exercicio.realizarTreino(30);
        }

    }
}