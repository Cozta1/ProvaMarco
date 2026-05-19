package main.java;

import java.util.Observable;
import java.util.Observer;

public class Tutor implements Observer {
    private String nome;
    private Animal animal;

    public Tutor(String nome, Animal animal) {
        this.nome = nome;
    }

    public void monitorar(Atendimento atendimento) {
        atendimento.addObserver(this);
    }

    @Override
    public void update(Observable observable, Object arg) {
        if (observable instanceof Atendimento) {
            System.out.println("Notificação para o Tutor " + this.nome +
                    ": O atendimento do pet " + this.animal.getNome() +
                    " mudou para o estado -> " + arg);
        }
    }
}

