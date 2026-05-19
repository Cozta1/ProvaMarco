package main.java;

import main.java.AtendimentoExtras.*;
import main.java.AtendimentoEstados.*;

import java.util.Observable;

public class Atendimento extends Observable implements IAtendimento {
    private AtendimentoEstado estado;
    private Animal animal;
    private ServicoVeterinario servicoBase;

    public Atendimento(Animal animal, ServicoVeterinario servicoBase) {
        this.animal = animal;
        this.servicoBase = servicoBase;
        this.estado = new AtendimentoEstadoAgendado();
    }

    public void setEstado(AtendimentoEstado estado) {
        this.estado = estado;
        setChanged();
        notifyObservers(estado.getNomeEstado());
    }

    public boolean iniciarAtendimento() { estado.iniciarAtendimento(this);
        return false;
    }
    public boolean finalizar() { estado.finalizar(this);
        return false;
    }
    public boolean cancelar() { estado.cancelar(this);
        return false;
    }

    @Override
    public double getValor() {
        return servicoBase.getPrecoBase();
    }

    @Override
    public String getDescricao() {
        return servicoBase.getNomeServico();
    }

    @Override
    public String toString() {
        return "Atendimento{" +
                "animal=" + animal.getNome() +
                ", estado=" + estado.getNomeEstado() +
                '}';
    }

    public AtendimentoEstado getEstado() {
        return estado;
    }
}