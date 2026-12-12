package clinica.infra;

import clinica.aplicacao.RegistroPacientes;
import clinica.dominio.Paciente;
import java.util.*;

public final class PacientesEmMemoria implements RegistroPacientes {
    private final List<Paciente> dados = new ArrayList<>();

    @Override
    public void inserir(Paciente paciente) {
        dados.add(paciente);
    }

    public List<Paciente> listar() {
        return List.copyOf(dados);
    }
}
