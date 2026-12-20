package techstore.util;

import java.util.Locale;

public final class FormatadorUtil {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");

    private FormatadorUtil() { }

    public static String moeda(double valor) {
        if (!Double.isFinite(valor)) throw new IllegalArgumentException("Valor monetário inválido.");
        return String.format(LOCALE_BR, "R$ %,.2f", valor);
    }
}