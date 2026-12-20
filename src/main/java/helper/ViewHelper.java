
package helper;

import java.text.NumberFormat;
import java.util.Locale;

public class ViewHelper {

    private ViewHelper() {
    }

    public static String formatarPreco(double preco) {

        NumberFormat formato = NumberFormat.getCurrencyInstance(
            new Locale("pt", "BR")
        );

        return formato.format(preco);
    }

    public static String escaparHTML(String texto) {

        if (texto == null) {
            return "";
        }

        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
