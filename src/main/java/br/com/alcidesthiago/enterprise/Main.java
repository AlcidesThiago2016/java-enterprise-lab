package br.com.alcidesthiago.enterprise;

import br.com.alcidesthiago.enterprise.annotation.Auditable;
import br.com.alcidesthiago.enterprise.annotation.BusinessService;
import br.com.alcidesthiago.enterprise.audit.AuditExecutor;
import br.com.alcidesthiago.enterprise.dto.EquipmentRequest;
import br.com.alcidesthiago.enterprise.dto.EquipmentResponse;
import br.com.alcidesthiago.enterprise.dto.HourMeterUpdateRequest;
import br.com.alcidesthiago.enterprise.equipamento.Caminhao;
import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import br.com.alcidesthiago.enterprise.equipamento.Perfuratriz;
import br.com.alcidesthiago.enterprise.equipamento.StatusEquipamento;
import br.com.alcidesthiago.enterprise.exception.DuplicateEquipmentException;
import br.com.alcidesthiago.enterprise.exception.EquipmentNotFoundException;
import br.com.alcidesthiago.enterprise.exception.InvalidHourMeterException;
import br.com.alcidesthiago.enterprise.exception.RepositoryException;
import br.com.alcidesthiago.enterprise.infrastructure.DatabaseConnection;
import br.com.alcidesthiago.enterprise.maintenance.GeneratorMaintenanceStrategy;
import br.com.alcidesthiago.enterprise.maintenance.StandardMaintenanceStrategy;
import br.com.alcidesthiago.enterprise.maintenance.TruckMaintenanceStrategy;
import br.com.alcidesthiago.enterprise.mapper.EquipmentMapper;
import br.com.alcidesthiago.enterprise.operacao.OperacaoPerfuracao;
import br.com.alcidesthiago.enterprise.operacao.OperacaoTransporte;
import br.com.alcidesthiago.enterprise.report.MaintenanceReportGenerator;
import br.com.alcidesthiago.enterprise.repository.EquipmentRepository;
import br.com.alcidesthiago.enterprise.repository.Repository;
import br.com.alcidesthiago.enterprise.service.EquipmentService;
import br.com.alcidesthiago.enterprise.tasks.*;
import br.com.alcidesthiago.enterprise.service.EquipamentHoursService;

import java.lang.reflect.Method;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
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

        testarDebugging();
        testarEquipmentNotFound(repository);
        testarDuplicateEquipment();
        testarEquipmentService();
        testarExceptionChaining();
        testarTryWithResources();
        testarDTOMapper();
        testarAnnotationReflection();
        testarAuditoria();
        testarSRP();
        testarOCP();
        testarLSP();
        testarISP();
        testarDIP();

    }

    private static void testarDIP() {
        System.out.println("--------------------");
        System.out.println("TESTE DEPENDENCY INVERSION PRINCIPLE");

        EquipmentRepository<Equipamento> repository =
            new Repository<>();

        EquipmentService service =
            new EquipmentService(repository);

        Equipamento equipamento = new Equipamento(
            1L,
            "EM800/30",
            "EM800",
            "CZM",
            1000.0
        );

        service.cadastrar(equipamento);

        service.atualizarHorimetro(1L, 1500.0);

        Equipamento encontrado = service.buscarPorId(1L);

        System.out.println(
            "Equipamento: " + encontrado.getNome()
        );

        System.out.println(
            "Horimetro: " + encontrado.getHorimetro()
        );

        System.out.println(
            "Total: " + service.listarTodos().size()
        ); 
    }

    private static void testarISP() {
        System.out.println("--------------------");
        System.out.println("TESTE INTERFACE SEGREGATION PRINCIPLE");

        OperacaoPerfuracao perfuratriz = new Perfuratriz(
            1L,
            "SANY SR180",
            "SR180",
            "SANY",
            2500.0
        );

        OperacaoTransporte caminhao = new Caminhao(
            2L,
            "VW 26220",
            "26220",
            "Volkswagen",
            5000.0
        );

        executarPerfuracao(perfuratriz);

        executarTransporte(caminhao);
    }

    public static void executarPerfuracao(
        OperacaoPerfuracao equipamentos) {
        System.out.println(equipamentos.simularPerfuracao());
    }
    
    public static void executarTransporte(
        OperacaoTransporte equipamentos) {
        System.out.println(equipamentos.simularTransporte());
    }

    private static void testarDebugging(){

        Equipamento equipamento = new Equipamento(
            100L,
            "EM800/30",
            "EM800",
            "CZM",
            1250.0
        );

        try {
            equipamento.atualizarHorimetro(500.0);
        } catch (InvalidHourMeterException e) {
            System.out.println("Tipo do Erro: " + e.getClass().getSimpleName());
            System.out.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("Operação finalizada.");
        }

        System.out.println("Horimetro atual: " + equipamento.getHorimetro());

    }
    
    private static void testarEquipmentNotFound(
        Repository<Equipamento> repository){

        System.out.println("----------------------");
        System.out.println("TESTE EQUIPAMENT NOT FOUND");
        
        try {
            Equipamento encontrado = 
                repository.findByIdOrThrow(1L);

            System.out.println("Encontrado: "
                    + encontrado.getNome());
            
            Equipamento inexistente = 
                repository.findByIdOrThrow(999L);

            System.out.println(inexistente.getNome());
        } catch (EquipmentNotFoundException e) {
            System.out.println("Tipo do Erro: " 
                + e.getClass().getSimpleName());

            System.out.println("Erro: " + e.getMessage());
        }finally {
            System.out.println("Consulta Finaliza.");
        }
    }
    
    private static void testarDuplicateEquipment(){

        System.out.println("-----------------");
        System.out.println("TESTE DUPLICATE EQUIPMENT");
        
        Repository<Equipamento> repositoryTeste =
            new Repository<>();
        
        Equipamento equipamento1 = new Equipamento(1L, "EM800/30", "EM800", "CZM", 750.0);
        Equipamento equipamento2 = new Equipamento(1L, "SANY SR180", "SR180", "SANY", 2500.0);
        
        try {
            repositoryTeste.saveOrThrow(equipamento1);
            System.out.println("Primeiro cadastro realizado.");
            
            repositoryTeste.saveOrThrow(equipamento2);
            System.out.println("Segundo cadastro realizado.");
        } catch (DuplicateEquipmentException e) {
            System.out.println("Tipo do Erro: " + e.getClass().getSimpleName());

            System.out.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("Cadastro finalizado.");
        }

        System.out.println("Total cadastro: "
                + repositoryTeste.listAll().size());
        
        repositoryTeste.listAll()
            .forEach(e -> System.out.println(
                    "Equipamento preservado: " + e.getNome()
            ));
    }
    
    private static void testarEquipmentService(){
        System.out.println("----------------");
        System.out.println("TESTE SERVICE LAYER");
        
        Repository<Equipamento> repository =
            new Repository<>();

        EquipmentService service = new EquipmentService(repository);
        
        Equipamento equipamento = new Equipamento(1L, "EM800/30", "EM800", "CZM", 1250.0);
        
        service.cadastrar(equipamento);
        
        try {
            service.atualizarHorimetro(1L, 1500.0);

            System.out.println("Horimetro atualizado: "
                + service.buscarPorId(1L).getHorimetro());
            service.atualizarHorimetro(1L, 500.0);
        } catch (InvalidHourMeterException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        try {
            service.buscarPorId(999L);
        } catch (EquipmentNotFoundException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        try {
            service.cadastrar(equipamento);
        } catch (DuplicateEquipmentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("Horimetro final: "
            + service.buscarPorId(1L).getHorimetro());

        System.out.println("Total de equipamentos: "
            + service.listarTodos().size());
    }
    
    private static void simularConsultaBanco() {
        try {
            throw  new SQLException(
                "Falha de conexão com o banco de dados"
            );
        }catch (SQLException e){
            throw new RepositoryException(
                "Não foi possível consultar os equipamentos.",
                e
            );
        }
    }
    
    private static void testarExceptionChaining(){
        System.out.println("--------------------");
        System.out.println("TESTAR EXCEPTION CHAINING");
        
        try {
            simularConsultaBanco();
        } catch (RepositoryException e) {
            System.out.println("Tipo de erro: "
                + e.getClass().getSimpleName());

            System.out.println("Messagem: "
                + e.getMessage());

            System.out.println("Tipo da causa: "
                + e.getCause().getClass().getSimpleName());

            System.out.println("Causa original: "
                + e.getCause().getMessage());
        }
    }
    
    private static void testarTryWithResources(){
        System.out.println("--------------------");
        System.out.println("TESTAR TRY WITH RESOURCES");
        
        try (DatabaseConnection connection = new DatabaseConnection()) {
            connection.executarConsulta();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println("Operação finalizada.");
    }
    
    private static void testarDTOMapper(){

        System.out.println("--------------------");
        System.out.println("TESTAR DTO E MAPPER");
        
        Repository<Equipamento> repository =
            new Repository<>();
        
        EquipmentService service = new EquipmentService(repository);

        EquipmentRequest request = new EquipmentRequest(
            1L,
            "EM800/30",
            "EM800",
            "CZM",
            1250.0
        );
        
        Equipamento equipamento = EquipmentMapper.toEntity(request);
        
        service.cadastrar(equipamento);

        HourMeterUpdateRequest update = new HourMeterUpdateRequest(1500.0);
        
        service.atualizarHorimetro(1L, update.horimetro());
        
        Equipamento equipamentoAtualizado = service.buscarPorId(1L);
        
        EquipmentResponse response = EquipmentMapper.toResponse(equipamentoAtualizado);

        System.out.println("Request: " + request);
        System.out.println("Response: " + response);
        System.out.println("Nome: " + response.nome());
        System.out.println("Horimetro: " + response.horimetro());
    }

    private static void testarAnnotationReflection() {
        System.out.println("--------------------");
        System.out.println("TESTE ANNOTATIONS E REFLECTION");

        Class<EquipmentService> classe = EquipmentService.class;

        System.out.println("Classe: " + classe.getSimpleName());
        
        if (classe.isAnnotationPresent(
            BusinessService.class)) {
            
            BusinessService annotation =
                classe.getAnnotation(BusinessService.class);

            System.out.println("Servico: " + annotation.value());
        }
        
        for(Method method : classe.getDeclaredMethods()){
            
            if (method.isAnnotationPresent(Auditable.class)) {
                Auditable annotation = method.getAnnotation(Auditable.class);

                System.out.println("Method: " + method.getName());
                System.out.println("Acao: " + annotation.action());
                
                System.out.println("----------------");
            }
        }
    }

    private static void testarAuditoria() {

        System.out.println("--------------------");
        System.out.println("TESTE AUDITORIA");

        Repository<Equipamento> repository =
            new Repository<>();

        EquipmentService service =
            new EquipmentService(repository);

        Equipamento equipamento = new Equipamento(
            1L,
            "EM800/30",
            "EM800",
            "CZM",
            1250.0
        );

        AuditExecutor.executar(
            service,
            "cadastrar",
            new Class<?>[] {Equipamento.class},
            equipamento
        );

        AuditExecutor.executar(
            service,
            "atualizarHorimetro",
            new Class<?>[] {Long.class, double.class},
            1L,
            1500.0
        );

        try {

            AuditExecutor.executar(
                service,
                "atualizarHorimetro",
                new Class<?>[] {Long.class, double.class},
                1L,
                500.0
            );

        } catch (InvalidHourMeterException e) {

            System.out.println("Erro tratado: "
                + e.getMessage());
        }

        System.out.println("Horimetro final: "
            + service.buscarPorId(1L).getHorimetro());
    }
    
    private static void testarSRP(){
        
        System.out.println("--------------------");
        System.out.println("TESTE SRP{");
        
        Repository<Equipamento> repository =
            new Repository<>();
        
        EquipmentService service =
            new EquipmentService(repository);
        
        Equipamento equipamento1 = new Equipamento(
            1L,
            "EM800/30",
            "EM800",
            "CZM",
            750.0
        );
        
        Equipamento equipamento2 = new Equipamento(
            2L,
            "SANY SR180",
            "SR180",
            "SANY",
            2500.0
        );
        
        service.cadastrar(equipamento1);
        service.cadastrar(equipamento2);
        
        service.registrarManutencao(1L);
        
        service.atualizarHorimetro(1L, 1250.0);

        MaintenanceReportGenerator generator = new MaintenanceReportGenerator();
        
        String relatorio = generator.gerar(
            service.listarTodos()
        );

        System.out.println(relatorio);
    }
    
    public static void testarOCP(){

        System.out.println("--------------------");
        System.out.println("TESTE OCP E STRATEGY");

        Equipamento perfuratriz = new Equipamento(
            1L,
            "EM800/30",
            "EM800",
            "CZM",
            1000.0,
            new StandardMaintenanceStrategy()
        );

        Equipamento caminhao = new Equipamento(
            2L,
            "VW 26220",
            "26220",
            "Volkswagen",
            1000.0,
            new TruckMaintenanceStrategy()
        );
        
        Equipamento gerador = new Equipamento(
            3L,
            "Gerador 150 KVA",
            "150 KVA",
            "Stemac",
            1000.0,
            new GeneratorMaintenanceStrategy()
        );
        
        perfuratriz.registrarManutencao();
        caminhao.registrarManutencao();
        gerador.registrarManutencao();
        
        perfuratriz.atualizarHorimetro(1300.0);
        caminhao.atualizarHorimetro(1300.0);
        gerador.atualizarHorimetro(1300.0);

        List<Equipamento> equipamentos = List.of(perfuratriz, caminhao, gerador);
        
        for (Equipamento equipamento : equipamentos) {
            System.out.println("O equipamento: " + equipamento.getNome());

            System.out.println("Horas Trabalhadas: " + equipamento.calcularHorasTrabalhadas());

            System.out.println("Horas restantes: " + equipamento.calcularHorasRestantes());

            System.out.println("Manutenção pendente: " + equipamento.isManutencaoPendente());

            System.out.println("---------------------------");
        }
    }
    
    public static void validarContratoHorimetro(
        Equipamento equipamento) {

        System.out.println("--------------------");
        System.out.println("Equipamento: " + equipamento.getNome());

        System.out.println(
            "Tipo: " + equipamento.getClass().getSimpleName()
        );

        System.out.println(
            "Horimetro Inicial: " + equipamento.getHorimetro()
        );
        
        equipamento.atualizarHorimetro(1500.0);

        System.out.println(
            "Horimetro Atualizado: " + equipamento.getHorimetro()
        );
        
        if(equipamento.getHorimetro() != 1500.0){
            throw new IllegalStateException(
                "Contrado violado: atualizacao incorreta"
            );
        }
        
        try {
            equipamento.atualizarHorimetro(1000.0);
            
            throw  new IllegalStateException(
                "Contrato violado: reducao permitida"
            );
        } catch (InvalidHourMeterException e){
            System.out.println("Erro esperado: " + e.getMessage());
        }
        
        if (equipamento.getHorimetro() != 1500.0) {
            throw new  IllegalStateException(
                "Contrato violado: horimetro alterado indevidamente"
            );
        }

        System.out.println(
            "Horimetro final: " + equipamento.getHorimetro()
        );

        System.out.println("Contrato respeitado!");
    }
    
    public static void testarLSP(){

        System.out.println("--------------------");
        System.out.println("TESTE LISKOV SUBSTITUTION PRINCIPLE");
        
        Equipamento equipamento = new Equipamento(
            1L,
            "EM800/30",
            "EM800",
            "CZM",
            1000.0
        );
        
        Equipamento perfuratriz = new Perfuratriz(
            2L,
            "SANY SR180",
            "SR180",
            "SANY",
            1000.0
        );

        Equipamento caminhao = new Caminhao(
            3L,
            "VW 26220",
            "26220",
            "Volkswagen",
            1000.0
        );

        List<Equipamento> equipamentos = List.of(
            equipamento,
            perfuratriz,
            caminhao
        );

        equipamentos.forEach(Main::validarContratoHorimetro);
    }
}
