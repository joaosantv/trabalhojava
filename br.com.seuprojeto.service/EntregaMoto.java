package br.com.seuprojeto.service;

// classe concreta implementando o contrato 
public class EntregaMoto implements Entregavel {
    
    // @Override pra garantir que tamo usando o metodo da interface
    @Override
    public void realizarEntrega() {
        // mensagem de entrega rapida que o pdf pediu [cite: 22]
        System.out.println("VRUM! Entrega rápida motorizada a caminho! 🏍️");
    }
}