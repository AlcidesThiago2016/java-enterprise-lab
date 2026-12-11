package br.com.alcidesthiago.enterprise.infrastructure;

public class DatabaseConnection  implements AutoCloseable{
    
    public DatabaseConnection(){
        System.out.println("Conexão Aberta.");
    }
    
    public void executarConsulta(){
        System.out.println("Executando Consulta.");
        throw new IllegalStateException(
            "Falha ao executar consulta"
        );
    }
    
    @Override
    public void close(){
        System.out.println("Conexão Encerrada.");
    }
}
