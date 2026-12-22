package br.com.alcidesthiago.enterprise.report;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class MaintenanceReportGenerator {
    
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    public String gerar(List<Equipamento> equipamentos) {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("RELATORIO DE MANUTENCAO PREVENTIVA\n");
        relatorio.append("----------------------------\n");
        
        for (Equipamento equipamento : equipamentos) {
            relatorio.append("Equipamento: ")
                .append(equipamento.getNome())
                .append("\n");
            
            relatorio.append("Horimetro Atual: ")
                .append(equipamento.getHorimetro())
                .append("\n");
            
            relatorio.append("Proxima Manutenção: ")
                .append(
                    equipamento.calcularProximaManutencao()
                        .map(data -> data.format(formatter))
                        .orElse("Sem Registros")
                )
                .append("\n");
            
            relatorio.append("Situação:")
                .append(
                    equipamento.isManutencaoPendente()
                        ? "PENDENTE"
                        : "EM DIA"
                )
                .append("\n");
            
            relatorio.append("---------------------------\n");
        }
        
        long totalPendentes = equipamentos.stream()
            .filter(Equipamento::isManutencaoPendente)
            .count();
        
        relatorio.append("Total de Equipamentos:")
            .append(equipamentos.size())
            .append("\n");
        
        relatorio.append("Manutenções Pendentes: ")
            .append(totalPendentes);
        
        return  relatorio.toString();
    }
}
