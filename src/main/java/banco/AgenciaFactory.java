package banco;

import java.util.HashMap;
import java.util.Map;

public class AgenciaFactory {
    private static Map<String, Agencia> agencias = new HashMap<>();

    public static Agencia getAgencia(String numero, String cidade) {
        String chave = numero + "-" + cidade;
        Agencia agencia = agencias.get(chave);

        if (agencia == null) {
            agencia = new Agencia(numero, cidade);
            agencias.put(chave, agencia);
        }

        return agencia;
    }

    public static int getTotalAgencias() {
        return agencias.size();
    }
}
