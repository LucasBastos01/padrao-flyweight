package banco;

public class Cliente {
    private String nome;
    private Agencia agencia;

    public Cliente(String nome, Agencia agencia) {
        this.nome = nome;
        this.agencia = agencia;
    }

    public String obterCliente() {
        return "Cliente{Nome:'" + this.nome + "', Agencia:'" + agencia.getNumero() + "', Cidade:'" + agencia.getCidade() + "'}";
    }
}
