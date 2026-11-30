package br.com.alcidesthiago.enterprise;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import br.com.alcidesthiago.enterprise.equipamento.Perfuratriz;
import br.com.alcidesthiago.enterprise.equipamento.StatusEquipamento;
import br.com.alcidesthiago.enterprise.repository.Repository;

import java.time.LocalDate;
import java.util.List;
import java.time.format.DateTimeFormatter;

public class Main {

    public static void main(String[] args) {

        Repository<Equipamento> repository = new Repository<>();
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        Equipamento equipamento = new Equipamento(1L,"EM800/30", "EM800", "CZM", 750.0);
        Equipamento sany = new Perfuratriz(2L, "SANY SR180", "SR180", "SANY", 2500.0);
        
        equipamento.registrarManutencao();
        equipamento.atualizarHorimetro(1250.0);
        
        double horasTrabalhadas = equipamento.calcularHorasTrabalhadas();

        System.out.println(equipamento.getNome() + " - " + horasTrabalhadas + " h");

        repository.save(equipamento);
        repository.save(sany);
        
        repository.findById(1L)
            .ifPresent(e -> System.out.println("Encontrado: " + e.getNome()));
        
        repository.listAll()
            .forEach(e -> System.out.println(
                e.getNome() + " - " + e.getHorimetro()
            ));

        System.out.println("Equipamentos acima de 2000 horas:");
        
        repository.findByHours(2000.0)
            .forEach(e -> System.out.println(
                                            e.getNome() + " - "
                                            + e.getHorimetro() + " h"
            ));
        
        repository.findByStatus(StatusEquipamento.ATIVO)
            .forEach(e -> System.out.println(e.getNome()));

        System.out.println("Ordenacao crescente:");
        
        repository.listByHour()
            .forEach(e -> System.out.println(e.getNome() + " - " + e.getHorimetro()));
        
        long ativos = repository.contByStatus(
            StatusEquipamento.ATIVO
        );

        System.out.println("Equipamentos Ativos: " + ativos);

        System.out.println("Total: " + repository.contByStatus(StatusEquipamento.ATIVO));
        //RespoSystem.out.println("Removido: " + repository.remove(1L));
        System.out.println("Total: " + repository.contByStatus(StatusEquipamento.ATIVO));
        System.out.println("Removido: " + repository.remove(999L));

        System.out.println("---------------------------------------");

        System.out.println("Ultima manutenção: " + equipamento.getDataUltimaManutencao());
        System.out.println("Proxima manutenção:" + equipamento.calcularProximaManutencao());
        System.out.println("Dias restantes: " + equipamento.calcularDiasRestantes());
        System.out.println("Horas trabalhadas: " + equipamento.calcularHorasTrabalhadas());
        System.out.println("Horas restantes: " + equipamento.calcularHorasRestantes());
        System.out.println("Manutenção pendente: " + equipamento.isManutencaoPendente());

        System.out.println("---------------------------------------");

        System.out.println(equipamento.getNome() + " - Manutenção pendente: " + equipamento.isManutencaoPendente());
        System.out.println(sany.getNome() + " - Manutenção pendente: " + sany.isManutencaoPendente());

        System.out.println("-------------------Optional---------------");
        System.out.println(equipamento.calcularProximaManutencao());
        System.out.println(equipamento.calcularDiasRestantes());
        System.out.println(sany.calcularProximaManutencao());
        System.out.println(sany.calcularDiasRestantes());

        System.out.println("---------------------------------------");
        System.out.println("Equipamentos com manutenção pendente: ");
        repository.findPendingMaintenance().forEach(e -> System.out.println(e.getNome()));

        System.out.println("---------------------------------------");
        System.out.println("Ordenação por próxima manutenção: ");
        repository.listByNextMaintenance()
            .forEach(e -> System.out.println(e.getNome() + " - " + e.calcularProximaManutencao()
                .map(data -> data.format(formatter))
                .orElse("Sem manutenção registrada!")
            ));

        System.out.println("Total de manutenções pendentes: "
         + repository.countPendingMaintenance());
        
        StringBuilder relatorio = new StringBuilder();
        
        relatorio.append("RELATORIO DE MANUTENCAO PREVENTIVA\n")
            .append("---------------------------------------------\n");
        
        for (Equipamento e : repository.listByNextMaintenance()) {
            relatorio.append("Equipamento: ")
                .append(e.getNome())
                .append("\n");
            
            relatorio.append("Horimetro Atual: ")
                .append(e.getHorimetro())
                .append("\n");
            
            relatorio.append("Proxima manutencao: ")
                .append(e.calcularProximaManutencao()
                    .map(data -> data.format(formatter))
                    .orElse("Sem Registro"))
                .append("\n");
            
            relatorio.append("Situação: ")
                .append(e.isManutencaoPendente()
                ? "PENDENTE" : "EM DIA")
                .append("\n");
            
            relatorio.append("-------------------------------------------\n");
        }
        
        relatorio.append("Total de manutenções pendentes: ")
            .append(repository.countPendingMaintenance());

        System.out.println(relatorio);
    }
}

