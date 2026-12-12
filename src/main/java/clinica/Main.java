package clinica;

import clinica.aplicacao.CadastroPaciente;
import clinica.dominio.Paciente;
import clinica.entrada.DataBrasileira;
import clinica.infra.PacientesEmMemoria;
import java.time.*;

public final class Main {
    private static Paciente exemplo(String nome, String data, String responsavel, String fone) {
        return new Paciente(nome, DataBrasileira.converter(data), responsavel, fone, null, "");
    }

    private static void verificar(String caso, boolean passou) {
        if (!passou) throw new AssertionError(caso);
        System.out.println("OK | " + caso);
    }

    private static void esperar(String caso, Class<? extends RuntimeException> tipo, Runnable teste) {
        try {
            teste.run();
        } catch (RuntimeException erro) {
            if (!tipo.isInstance(erro)) throw erro;
            verificar(caso, true);
            return;
        }
        throw new AssertionError(caso);
    }

    public static void main(String[] args) {
        Clock hoje = Clock.fixed(Instant.parse("2026-12-12T12:00:00Z"), ZoneOffset.UTC);
        var memoria = new PacientesEmMemoria();
        var cadastro = new CadastroPaciente(memoria, hoje);
        String fone = "(79) 90000-0000";
        String data = "29/02/2020";
        var paciente = exemplo(" Ana ", data, " Rui ", fone);
        cadastro.cadastrar(paciente);
        verificar("Cadastro em ano bissexto", memoria.listar().equals(java.util.List.of(paciente)));
        verificar("Nome e telefone normalizados", paciente.nome().equals("Ana")
                && paciente.telefone().equals("79900000000"));
        var invalido = IllegalArgumentException.class;
        esperar("Data impossível", invalido, () -> DataBrasileira.converter("31/02/2020"));
        esperar("Formato incorreto", invalido, () -> DataBrasileira.converter("2020-01-01"));
        esperar("Nascimento futuro", invalido,
                () -> cadastro.cadastrar(exemplo("Ana", "13/12/2026", "Rui", fone)));
        esperar("Nome vazio", invalido, () -> exemplo(" ", data, "Rui", fone));
        esperar("Responsável ausente", invalido, () -> exemplo("Ana", data, null, fone));
        esperar("Telefone curto", invalido, () -> exemplo("Ana", data, "Rui", "123"));
        verificar("Nenhum registro inválido gravado", memoria.listar().size() == 1);
        var falha = new CadastroPaciente(p -> { throw new IllegalStateException(); }, hoje);
        esperar("Falha de gravação propagada", IllegalStateException.class,
                () -> falha.cadastrar(paciente));
    }
}
