package main.java.AtendimentoEstados;
import main.java.*;

public class AtendimentoEstadoAgendado extends AtendimentoEstado {

    @Override
    public String getNomeEstado() { return "Agendado"; }

    @Override
    public boolean iniciarAtendimento(Atendimento atendimento) {
        atendimento.setEstado(new AtendimentoEstadoEmAtendimento());
        return true;
    }

    @Override
    public boolean cancelar(Atendimento atendimento) {
        atendimento.setEstado(new AtendimentoEstadoCancelado());
        return true;
    }
}
