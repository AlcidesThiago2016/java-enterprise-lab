package br.com.alcidesthiago.enterprise.tasks;

import java.util.concurrent.atomic.AtomicLong;

public class AtomicCounter {
    
    private final AtomicLong contador = new AtomicLong(0);
    
    public void  incrementar(){
        contador.incrementAndGet();
    }
    
    public long getContador(){
        return  contador.get();
    }
    
    public void incrementarComCAS(){
        
        long valorAtual;
        long novoValor;
        
        do {
            valorAtual = contador.get();
            novoValor = valorAtual + 1;
        } while (!contador.compareAndSet(
            valorAtual,
            novoValor
        ));
    }
}
