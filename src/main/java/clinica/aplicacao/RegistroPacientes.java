package clinica.aplicacao;

import clinica.dominio.Paciente;

@FunctionalInterface
public interface RegistroPacientes {
    /** Grava um paciente ou lança IllegalStateException se a operação falhar. */
    void inserir(Paciente paciente);
}
