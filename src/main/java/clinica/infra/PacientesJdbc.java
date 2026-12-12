package clinica.infra;

import clinica.aplicacao.RegistroPacientes;
import clinica.dominio.Paciente;
import java.sql.*;
import javax.sql.DataSource;

public final class PacientesJdbc implements RegistroPacientes {
    private static final String SQL = """
        INSERT INTO Paciente (nome, dataNascimento, responsavel,
            telefoneResponsavel, endereco, observacoes)
        VALUES (?, ?, ?, ?, ?, ?)
        """;
    private final DataSource fonte;

    public PacientesJdbc(DataSource fonte) {
        this.fonte = fonte;
    }

    @Override
    public void inserir(Paciente paciente) {
        try (Connection conexao = fonte.getConnection();
             PreparedStatement comando = conexao.prepareStatement(SQL)) {
            comando.setString(1, paciente.nome());
            comando.setDate(2, Date.valueOf(paciente.nascimento()));
            comando.setString(3, paciente.responsavel());
            comando.setString(4, paciente.telefone());
            comando.setString(5, paciente.endereco());
            comando.setString(6, paciente.observacoes());
            if (comando.executeUpdate() != 1)
                throw new IllegalStateException("Inserção não confirmada");
        } catch (SQLException erro) {
            throw new IllegalStateException("Falha ao gravar paciente", erro);
        }
    }
}
