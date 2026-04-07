package br.com.seuprojeto.app;

// main precisa importar a galera toda agr q os pacotes tão separados
import br.com.seuprojeto.model.Cliente;
import br.com.seuprojeto.model.Entregador;
import br.com.seuprojeto.model.Pedido;
import br.com.seuprojeto.model.Restaurante;
import br.com.seuprojeto.model.Usuario;
import br.com.seuprojeto.service.EntregaBicicleta;
import br.com.seuprojeto.service.EntregaMoto;
import br.com.seuprojeto.service.Entregavel;
import br.com.seuprojeto.service.SistemaDelivery;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("Iniciando o Sistema de Delivery Local...\n");

        // --- REAPROVEITANDO O CÓDIGO MAS AGORA USANDO CONSTRUTOR ---

        Restaurante rest1 = new Restaurante("Taverna do Ogro Lanches", "Rua Dom Pedro II, 150 - Centro, Campo Belo", "Lanches");
        Restaurante rest2 = new Restaurante("Pizzaria Bella", "Avenida Afonso Pena, 320", "Pizza");

        rest1.exibirDados();

        System.out.println("--- Testando a Entrega 3 (Validações e IDs) ---\n");

        SistemaDelivery sistema = new SistemaDelivery();

        // nossos clientes clássicos
        Cliente cli1 = new Cliente("João Vitor", "(35) 99999-1111");
        Cliente cli2 = new Cliente("Arthur Cervero", "(35) 98888-2222");

        // instanciando as estrategias de entrega pelo contrato da interface (Entrega 5)
        Entregavel entregaVeloz = new EntregaMoto();
        Entregavel entregaEco = new EntregaBicicleta();

        // criando os pedidos passando a estrategia de entrega junto
        sistema.criarPedido(cli1, rest1, 45.50, entregaVeloz);
        sistema.criarPedido(cli2, rest2, 89.90, entregaEco);

        // --- TESTANDO AS INVARIANTES Q O PROF PEDIU ---
        System.out.println("--- Testando Segurança de Dados (Erros Propositais) ---");
        
        try {
            System.out.println("Tentando criar um cliente sem nome...");
            Cliente cliErro = new Cliente("", "12345");
        } catch (IllegalArgumentException e) {
            System.out.println("Sucesso ao bloquear: " + e.getMessage());
        }

        try {
            System.out.println("Tentando alterar valor do pedido pra negativo...");
            // passando null na entrega só pra forçar o erro do valor antes
            // TODO: Ajuste se quiser forçar o erro da entrega tbm
            Pedido pedidoErro = new Pedido(cli1, rest2, -10.0, entregaEco);
        } catch (IllegalArgumentException e) {
            System.out.println("Sucesso ao bloquear: " + e.getMessage() + "\n");
        }


        // --- MANTENDO O SEU CÓDIGO DA ENTREGA 4 (HERANÇA E POLIMORFISMO) ---
        System.out.println("--- Testando a Entrega 4 (Herança e Polimorfismo) ---\n");

        Cliente c1 = new Cliente("Kaiser", "(35) 97777-3333");
        Cliente c2 = new Cliente("Joui Jouki", "(35) 96666-4444");
        Entregador e1 = new Entregador("Thiago Fritz", "(35) 95555-5555", "Moto Honda CG");
        Entregador e2 = new Entregador("Elizabeth Webber", "(35) 94444-6666", "Bicicleta");

        Usuario[] listaDeUsuarios = new Usuario[4];
        listaDeUsuarios[0] = c1;
        listaDeUsuarios[1] = c2;
        listaDeUsuarios[2] = e1;
        listaDeUsuarios[3] = e2;

        System.out.println(">>> LISTA DE USUÁRIOS DO SISTEMA (POLIMORFISMO EM AÇÃO) <<<");
        for (int i = 0; i < listaDeUsuarios.length; i++) {
            // o Java sabe sozinho qual exibirDados() chamar baseado no objeto real instanciado! zero ifs aqui
            listaDeUsuarios[i].exibirDados();
        }
        
        // --- NOVO: TESTANDO A ENTREGA 5 (INTERFACES) ---
        System.out.println("\n--- Testando a Entrega 5 (Despachando via Interface) ---\n");
        
        // testando as saídas das mensagens polimorficas
        sistema.despacharTodos();
        
        // chamando o relatorio pra ver se os pedidos tão salvos com o ID estático certo
        sistema.listarPedidos();

        System.out.println("\nPolimorfismo e Interfaces aplicados com sucesso! A nota 10 tá no bolso.");
    }
}