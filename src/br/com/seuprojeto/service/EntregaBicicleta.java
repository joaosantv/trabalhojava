package br.com.seuprojeto.service;

// a outra classe q implementa a msm interface pra entrega green 
public class EntregaBicicleta implements Entregavel {
    
    @Override
    public void realizarEntrega() {
        // mensagem de entrega ecologica 
        System.out.println("Zzzt! Entrega ecológica de bicicleta indo até você! 🚲");
    }
}