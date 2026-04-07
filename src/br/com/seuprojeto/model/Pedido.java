package br.com.seuprojeto.model;

// importando a interface pq ela ta no pacote service
import br.com.seuprojeto.service.Entregavel; 

public class Pedido {
    // aqui tá o static que o prof pediu pra controlar o ID global
    private static int contadorGlobal = 1; 
    
    // atributos de instância, agora tudo private
    private int id;
    private Cliente cliente;
    private Restaurante restaurante;
    private double valorTotal;
    
    // atributo da interface pro polimorfismo rolar (exigencia do pdf dessa semana)
    private Entregavel tipoEntrega; 

    // construtor ja pede a estrategia de entrega junto com o resto logo de cara
    public Pedido(Cliente cliente, Restaurante restaurante, double valorTotal, Entregavel tipoEntrega) {
        // não pode deixar criar pedido com cliente/restaurante nulo
        if (cliente == null) {
            throw new IllegalArgumentException("Erro: O pedido deve ter um Cliente associado.");
        }
        if (restaurante == null) {
            throw new IllegalArgumentException("Erro: O pedido deve ter um Restaurante associado.");
        }
        if (tipoEntrega == null) {
            throw new IllegalArgumentException("Erro: Defina como o pedido vai ser entregue.");
        }
        
        // pega o ID atual e já soma pro próximo pedido
        this.id = contadorGlobal++; 
        this.cliente = cliente;
        this.restaurante = restaurante;
        this.tipoEntrega = tipoEntrega;
        
        // chama o setter pra validar se o valor é negativo
        setValorTotal(valorTotal); 
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Restaurante getRestaurante() {
        return restaurante;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    // validação de dados: valor não pode ser menor que zero
    public void setValorTotal(double valorTotal) {
        if (valorTotal < 0) {
            throw new IllegalArgumentException("Erro: O valor do pedido não pode ser negativo.");
        }
        this.valorTotal = valorTotal;
    }

    // metodo pra chamar a entrega sem saber se é moto ou bike
    public void despachar() {
        System.out.println("Despachando Pedido #" + id + " para " + cliente.getNome() + "...");
        tipoEntrega.realizarEntrega();
        System.out.println("-------------------------------------------------");
    }

    public void exibirDetalhes() {
        System.out.println("=== Detalhes do Pedido #" + id + " ===");
        // pegando o nome via getter agora que o acesso é private
        System.out.println("Comprador: " + cliente.getNome());
        System.out.println("Local: " + restaurante.getNome());
        System.out.println("Valor: R$ " + valorTotal);
        System.out.println("==========================\n");
    }
}