package br.com.alcidesthiago.enterprise;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import br.com.alcidesthiago.enterprise.equipamento.Perfuratriz;
import br.com.alcidesthiago.enterprise.equipamento.StatusEquipamento;
import br.com.alcidesthiago.enterprise.repository.Repository;
import br.com.alcidesthiago.enterprise.tasks.*;
import service.EquipamentHoursService;

import java.time.LocalDate;
import java.util.List;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException{

        Repository<Equipamento> repository = new Repository<>();
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        Equipamento equipamento = new Equipamento(1L,"EM800/30", "EM800", "CZM", 750.0);
        Equipamento sany = new Perfuratriz(2L, "SANY SR180", "SR180", "SANY", 2500.0);
        Equipamento teste = new Equipamento(99L, "Equipamento Teste", "Teste", "CZM", 750.0);
        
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

        System.out.println("---------------------------------------");
        System.out.println("EXECUTOR SERVICE - THREAD POOL");

        long inicio = System.nanoTime();

        ExecutorService executor =
            Executors.newFixedThreadPool(2);

        executor.execute(new MaintenanceTask(repository));

        executor.execute(new MonitoringTask(repository));

        executor.shutdown();

        boolean finalizado =
            executor.awaitTermination(1, TimeUnit.MINUTES);

        long fim = System.nanoTime();

        double segundos = (fim - inicio) / 1_000_000_000.0;

        System.out.println("Executor finalizado: " + finalizado);

        System.out.printf(
            "Tempo de execução: %.2f segundos%n", segundos
        );

        if (!finalizado) {
            executor.shutdownNow();
            throw new IllegalStateException(
                "Tempo limite de execução excedido"
            );
        }

        System.out.println("-------------------");
        
        Thread thread1 = new Thread(
            new HourUpdateTask(teste),
            "Update-Thread-1"
        );

        Thread thread2 = new Thread(
            new HourUpdateTask(teste),
            "Update-Thread-2"
        );
        
        thread1.start();
        thread2.start();
        
        thread1.join();
        thread2.join();

        System.out.println("Horimetro Esperado: 200750.0");
        System.out.println("Horimetro Real: "
                + teste.getHorimetro());


        AtomicCounter counter = new AtomicCounter();
        
        Runnable tarefa = () -> {
            for (int i = 0; i < 100_000; i++){
                counter.incrementarComCAS();
            }
        };
        
        Thread atomicThread1 = new Thread(tarefa);
        Thread atomicThread2 = new Thread(tarefa);
        
        atomicThread1.start();
        atomicThread2.start();
        
        atomicThread1.join();
        atomicThread2.join();

        System.out.println("Contador esperado: 200000");
        System.out.println("Contador Real: " + counter.getContador());
        
        Repository<Equipamento> repositoryTeste = new Repository<>();
        
        Thread registrationThread1 = new Thread(
            new EquipamentRegistrationTask(repositoryTeste, 1L),
            "Registration-Thread-1"
        );

        Thread registrationThread2 = new Thread(
            new EquipamentRegistrationTask(repositoryTeste, 10001L),
            "Registration-Thread-2"
        );

        registrationThread1.start();
        registrationThread2.start();

        registrationThread1.join();
        registrationThread2.join();

        System.out.println("Total esperado: 20000");

        System.out.println("Total real: "
            + repositoryTeste.listAll().size());


        Repository<Equipamento> repositoryDuplicidade =
            new Repository<>();

        Equipamento equipamento1 = new Equipamento(
            1L, "EM800/30", "EM800", "CZM", 750.0
        );

        Equipamento equipamento2 = new Equipamento(
            1L, "SANY SR180", "SR180", "SANY", 1000.0
        );

        Thread cadastro1 = new Thread(() -> {

            boolean resultado =
                repositoryDuplicidade.saveIfAbsent(equipamento1);

            System.out.println("Cadastro 1: " + resultado);
        });

        Thread cadastro2 = new Thread(() -> {

            boolean resultado =
                repositoryDuplicidade.saveIfAbsent(equipamento2);

            System.out.println("Cadastro 2: " + resultado);
        });

        cadastro1.start();
        cadastro2.start();

        cadastro1.join();
        cadastro2.join();

        repositoryDuplicidade.listAll()
            .forEach(e -> System.out.println(
                "Equipamento cadastrado: " + e.getNome()
            ));

        Repository<Equipamento> repositoryFactory =
            new Repository<>();

        Runnable tarefaCadastro = () -> {

            Equipamento equipamento6 = repositoryFactory.findOrCreate(
                1L,
                id -> {
                    System.out.println(
                        "Criando equipamento: "
                            + Thread.currentThread().getName()
                    );

                    return new Equipamento(
                        id,
                        "EM800/30",
                        "EM800",
                        "CZM",
                        750.0
                    );
                }
            );

            System.out.println(
                Thread.currentThread().getName()
                    + " encontrou: "
                    + equipamento.getNome()
            );
        };

        Thread factoryThread1 = new Thread(
            tarefaCadastro, "Factory-Thread-1"
        );

        Thread factoryThread2 = new Thread(
            tarefaCadastro, "Factory-Thread-2"
        );

        factoryThread1.start();
        factoryThread2.start();

        factoryThread1.join();
        factoryThread2.join();

        System.out.println(
            "Total cadastrado: "
                + repositoryFactory.listAll().size()
        );

        EquipamentHoursService hoursService =
            new EquipamentHoursService();

        Runnable hoursTask = () -> {

            for (int i = 0; i < 100_000; i++) {

                hoursService.registrarHoras(1L, 1.0);
            }
        };

        Thread hoursThread1 = new Thread(hoursTask);
        Thread hoursThread2 = new Thread(hoursTask);

        hoursThread1.start();
        hoursThread2.start();

        hoursThread1.join();
        hoursThread2.join();

        System.out.println("Horas esperadas: 200000.0");

        System.out.println("Horas registradas: "
            + hoursService.consultarHoras(1L));
    }
}

