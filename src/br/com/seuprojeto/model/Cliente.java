package br.com.seuprojeto.model;

public class Cliente extends Usuario {
    
    // construtor pra obrigar a passar os dados na hora de criar
    // agora ele repassa pro construtor da classe pai (Usuario) usando o super
    public Cliente(String nome, String telefone) {
        super(nome, telefone);
    }

    // metodo de boa só pra testar se o cliente ta salvo
    // usando @Override como o prof pediu pra sobrescrever o comportamento
    @Override
    public void exibirDados() {
        // pegando os dados via getter porque na classe pai eles são private (encapsulamento)
        System.out.println("[CLIENTE] Nome: " + getNome() + " | Tel: " + getTelefone());
    }
}