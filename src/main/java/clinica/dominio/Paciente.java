package clinica.dominio;

import java.time.LocalDate;

public record Paciente(String nome, LocalDate nascimento, String responsavel,
                       String telefone, String endereco, String observacoes) {
    public Paciente {
        nome = obrigatorio(nome, "Nome");
        responsavel = obrigatorio(responsavel, "Responsável");
        if (nascimento == null) throw new IllegalArgumentException("Informe a data");
        telefone = obrigatorio(telefone, "Telefone").replaceAll("[ ()-]", "");
        if (!telefone.matches("[0-9]{10,11}"))
            throw new IllegalArgumentException("Informe telefone com DDD");
        endereco = endereco == null ? "" : endereco.strip();
        observacoes = observacoes == null ? "" : observacoes.strip();
    }

    private static String obrigatorio(String texto, String campo) {
        if (texto == null || texto.isBlank())
            throw new IllegalArgumentException(campo + " obrigatório");
        return texto.strip();
    }
}
