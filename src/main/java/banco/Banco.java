package banco;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private List<Cliente> clientes = new ArrayList<>();

    public void cadastrarCliente(String nomeCliente, String numeroAgencia, String cidade) {
        Agencia agencia = AgenciaFactory.getAgencia(numeroAgencia, cidade);
        Cliente cliente = new Cliente(nomeCliente, agencia);
        clientes.add(cliente);
    }

    public List<String> obterClientes() {
        List<String> saida = new ArrayList<String>();
        for (Cliente cliente : this.clientes) {
            saida.add(cliente.obterCliente());
        }
        return saida;
    }
}
