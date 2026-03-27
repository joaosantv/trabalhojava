package br.com.seuprojeto.service;

import br.com.seuprojeto.model.Cliente;
import br.com.seuprojeto.model.Pedido;
import br.com.seuprojeto.model.Restaurante;

public class SistemaDelivery {
    // mantive o vetor normal com contador que a gente já tava usando
    private Pedido[] listaDePedidos = new Pedido[50];
    private int contadorPedidos = 0;

    // atualizei o metodo pra receber a interface de entrega tb (exigencia da entrega 5)
    public void criarPedido(Cliente c, Restaurante r, double valor, Entregavel formaEntrega) {
        // instanciando o pedido novo e já passando os parametros e a estrategia pro construtor
        Pedido novo = new Pedido(c, r, valor, formaEntrega);

        // salva na posição atual do vetor e sobe o contador
        listaDePedidos[contadorPedidos] = novo;
        contadorPedidos++;
        
        // pegando o ID automatico e o nome pelo getter
        System.out.println("-> Pedido #" + novo.getId() + " criado com sucesso!\n");
    }

    // for simples pra passar pelo vetor e printar tudo
    public void listarPedidos() {
        System.out.println(">>> RELATÓRIO DE PEDIDOS <<<");
        for (int i = 0; i < contadorPedidos; i++) {
            listaDePedidos[i].exibirDetalhes();
        }
    }

    // metodo novo da entrega 5 pra testar o polimorfismo das entregas
    public void despacharTodos() {
        System.out.println(">>> DESPACHANDO ENTREGAS <<<");
        for (int i = 0; i < contadorPedidos; i++) {
            listaDePedidos[i].despachar();
        }
    }
}