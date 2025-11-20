package br.icev.vendas;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class UtilDinheiro {

    public static String formatar(BigDecimal valor) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return nf.format(valor);
    }
}
