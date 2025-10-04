package banco;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveRetornarClientes() {
        Banco banco = new Banco();
        banco.cadastrarCliente("Cliente 1", "001", "Vassouras");
        banco.cadastrarCliente("Cliente 2", "001", "Valença");
        banco.cadastrarCliente("Cliente 3", "001", "Vassouras");
        banco.cadastrarCliente("Cliente 4", "002", "Vassouras");
        banco.cadastrarCliente("Cliente 5", "003", "Volta Redonda");

        List<String> saida = Arrays.asList(
                "Cliente{Nome:'Cliente 1', Agencia:'001', Cidade:'Vassouras'}",
                "Cliente{Nome:'Cliente 2', Agencia:'001', Cidade:'Valença'}",
                "Cliente{Nome:'Cliente 3', Agencia:'001', Cidade:'Vassouras'}",
                "Cliente{Nome:'Cliente 4', Agencia:'002', Cidade:'Vassouras'}",
                "Cliente{Nome:'Cliente 5', Agencia:'003', Cidade:'Volta Redonda'}"
        );

        assertEquals(saida, banco.obterClientes());
    }

    @Test
    void deveRetornarTotalAgencias() {
        Banco banco = new Banco();
        banco.cadastrarCliente("Cliente 1", "001", "Vassouras");
        banco.cadastrarCliente("Cliente 2", "001", "Valença");
        banco.cadastrarCliente("Cliente 3", "001", "Vassouras");
        banco.cadastrarCliente("Cliente 4", "002", "Vassouras");
        banco.cadastrarCliente("Cliente 5", "003", "Volta Redonda");

        assertEquals(4, AgenciaFactory.getTotalAgencias());
    }
}