package br.com.alcidesthiago.enterprise.audit;

import br.com.alcidesthiago.enterprise.annotation.Auditable;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

public class AuditExecutor {
    
    public static Object executar(
        Object target,
        String nomeMetodo,
        Class<?>[] tipoParametros,
        Object... argumentos){
        
        try {
            Method method = target.getClass()
                .getMethod(nomeMetodo, tipoParametros);

            Auditable annotation = method.getAnnotation(Auditable.class);
            
            if (annotation != null) {
                System.out.println("[AUDITORIA] Inicio: "
                    + annotation.action());

                System.out.println("[AUDITORIA] Data: "
                    + LocalDateTime.now());
            }
            
            Object resultado = method.invoke(
                target, argumentos
            );
            
            if (annotation != null) {
                System.out.println("[AUDITORIA] Sucesso: "
                    + annotation.action());
            }
            
            return  resultado;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();

            System.out.println("[AUDITORIA] Falha: "
                    + cause.getMessage());
            
            if (cause instanceof RuntimeException runtimeException) {
                throw runtimeException;
            }
            
            if (cause instanceof Error error) {
                throw error;
            }
            
            throw new RuntimeException(
                "Falha na operacao", cause
            );
        }catch (ReflectiveOperationException e){
            throw  new IllegalStateException("Falha ao executar o metodo", e);
        }
    }
}
