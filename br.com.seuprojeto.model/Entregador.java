package br.com.seuprojeto.model;

public class Entregador extends Usuario {
    // atributo especifico do entregador, private como o pdf mandou (encapsulamento)
    private String veiculo;

    // construtor obrigando a passar os dados base + o veiculo
    public Entregador(String nome, String telefone, String veiculo) {
        super(nome, telefone); // manda nome e telefone pra classe pai
        this.veiculo = veiculo;
    }

    public String getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(String veiculo) {
        this.veiculo = veiculo;
    }

    // usando @Override pra sobrescrever o comportamento de exibir dados pro entregador
    @Override
    public void exibirDados() {
        System.out.println("[ENTREGADOR] Nome: " + getNome() + " | Veículo: " + veiculo + " | Tel: " + getTelefone());
    }
}