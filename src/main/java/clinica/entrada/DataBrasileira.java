package clinica.entrada;

import java.time.LocalDate;
import java.time.format.*;

public final class DataBrasileira {
    private static final DateTimeFormatter FORMATO =
        DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private DataBrasileira() {}

    public static LocalDate converter(String texto) {
        try {
            return LocalDate.parse(texto == null ? "" : texto.strip(), FORMATO);
        } catch (DateTimeParseException erro) {
            throw new IllegalArgumentException("Use uma data válida em dd/MM/aaaa", erro);
        }
    }
}
