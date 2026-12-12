package clinica.aplicacao;

import clinica.dominio.Paciente;
import java.time.Clock;
import java.time.LocalDate;
import java.util.Objects;

public final class CadastroPaciente {
    private final RegistroPacientes registro;
    private final Clock relogio;

    public CadastroPaciente(RegistroPacientes registro, Clock relogio) {
        this.registro = Objects.requireNonNull(registro);
        this.relogio = Objects.requireNonNull(relogio);
    }

    public void cadastrar(Paciente paciente) {
        if (paciente == null) throw new IllegalArgumentException("Informe o paciente");
        if (paciente.nascimento().isAfter(LocalDate.now(relogio)))
            throw new IllegalArgumentException("Nascimento no futuro");
        registro.inserir(paciente);
    }
}
