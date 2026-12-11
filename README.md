# Java Enterprise Lab

![Java](https://img.shields.io/badge/Java-21-orange)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![Status](https://img.shields.io/badge/Status-Em%20Desenvolvimento-blue)
![Architecture](https://img.shields.io/badge/Architecture-Layered-green)

Laboratório prático de desenvolvimento backend com Java 21, orientado à consolidação de fundamentos da linguagem, engenharia de software, arquitetura, concorrência, tratamento de exceções e boas práticas de desenvolvimento aplicadas a cenários empresariais.

O projeto evolui incrementalmente, partindo de Java puro até a construção de aplicações empresariais utilizando Spring Boot, persistência de dados, segurança, mensageria, observabilidade e inteligência artificial.

---

## 1. Objetivo

Transformar conhecimentos teóricos em soluções práticas, utilizando problemas inspirados em operações empresariais reais.

### Domínios de interesse

- Gestão de equipamentos.
- Logística.
- Estoque e almoxarifado.
- Compras e suprimentos.
- Manutenção preventiva e corretiva.
- Controle de abastecimentos.
- Monitoramento operacional.
- Gestão de processos empresariais.

### Objetivos técnicos

- Consolidar os fundamentos de Java.
- Desenvolver aplicações orientadas a objetos.
- Aplicar princípios de engenharia de software.
- Implementar regras de negócio encapsuladas.
- Compreender mecanismos de concorrência.
- Garantir a integridade dos dados.
- Desenvolver estratégias de tratamento de falhas.
- Separar responsabilidades arquiteturais.
- Evoluir para aplicações backend empresariais.

---

## 2. Status atual do projeto

**Em desenvolvimento incremental.**

Atualmente, o projeto utiliza Java puro, sem dependência de frameworks de aplicação ou bancos de dados externos.

| Módulo | Status |
|---|---|
| Fundamentos de Java | Concluído |
| Programação Orientada a Objetos | Concluído |
| Collections Framework | Concluído |
| Generics | Concluído |
| Manipulação de dados | Concluído |
| Programação funcional e Streams | Concluído |
| Repositório genérico em memória | Implementado |
| Date and Time API | Concluído |
| Controle de manutenção preventiva | Implementado |
| Concorrência e Thread Safety | Implementado |
| Debugging e tratamento de exceções | Estudado |
| Custom Exceptions | Implementado |
| Service Layer | Implementado |
| Dependency Injection | Implementado manualmente |
| Gerenciamento de recursos | Implementado em simulação |
| Testes automatizados | Planejado |
| Spring Boot | Planejado |
| Persistência de dados | Planejado |
| Arquitetura avançada | Planejado |

---

## 3. Tecnologias e ferramentas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação |
| Maven | Gerenciamento de dependências e build |
| IntelliJ IDEA | Ambiente de desenvolvimento |
| Git | Controle de versão |
| GitHub | Versionamento remoto e portfólio |
| Java Collections Framework | Estruturas de dados |
| Java Stream API | Processamento funcional de coleções |
| Java Date and Time API | Manipulação de datas e horários |
| Java Concurrency API | Processamento concorrente |
| Java Exception API | Tratamento e propagação de falhas |

---

## 4. Arquitetura atual

O projeto está evoluindo para uma arquitetura em camadas, com separação entre apresentação, regras de negócio, coordenação de operações, armazenamento e infraestrutura.

```mermaid
flowchart TD
    A[Presentation - Main] --> B[Service Layer]
    B --> C[Domain - Equipamento]
    B --> D[Repository]
    D --> E[ConcurrentHashMap]
    A --> F[Concurrent Tasks]
    F --> D
    C -.-> G[Custom Exceptions]
    D -.-> G
    H[Infrastructure - Simulação] -.-> G
```

### Responsabilidades

| Camada | Responsabilidade |
|---|---|
| Presentation | Entrada da aplicação e execução dos experimentos |
| Domain | Entidades, comportamentos e regras de negócio |
| Service | Coordenação das operações e casos de uso |
| Repository | Armazenamento e recuperação de equipamentos |
| Tasks | Execução de tarefas concorrentes |
| Exception | Representação de falhas específicas |
| Infrastructure | Simulação de recursos externos |

### Princípios introduzidos

- Separation of Concerns.
- Encapsulamento.
- Reutilização de código.
- DRY — Don't Repeat Yourself.
- Repository Pattern.
- Service Layer Pattern.
- Dependency Injection.
- Programação orientada a interfaces.
- Propagação controlada de exceções.
- Atomicidade de operações específicas.

A arquitetura atual representa uma etapa de aprendizado e ainda não constitui uma implementação completa de Clean Architecture ou Domain-Driven Design.

---

## 5. Organização lógica do projeto

```text
java-enterprise-lab
│
├── src
│   └── main
│       └── java
│           └── br.com.alcidesthiago.enterprise
│               │
│               ├── equipamento
│               │   ├── Equipamento.java
│               │   ├── Perfuratriz.java
│               │   ├── Caminhao.java
│               │   ├── Motor.java
│               │   └── StatusEquipamento.java
│               │
│               ├── repository
│               │   └── Repository.java
│               │
│               ├── service
│               │   ├── EquipmentService.java
│               │   └── EquipamentHoursService.java
│               │
│               ├── tasks
│               │   ├── MaintenanceTask.java
│               │   ├── MonitoringTask.java
│               │   ├── HourUpdateTask.java
│               │   ├── AtomicCounter.java
│               │   └── EquipamentRegistrationTask.java
│               │
│               ├── exception
│               │   ├── InvalidHourMeterException.java
│               │   ├── EquipmentNotFoundException.java
│               │   ├── DuplicateEquipmentException.java
│               │   └── RepositoryException.java
│               │
│               ├── infrastructure
│               │   └── DatabaseConnection.java
│               │
│               └── Main.java
│
├── pom.xml
└── README.md
```

A estrutura representa a organização lógica dos principais componentes desenvolvidos. A padronização definitiva dos pacotes, nomes de classes e separação dos experimentos permanece como atividade de evolução.

---

## 6. Domínio de equipamentos

O primeiro domínio do laboratório representa equipamentos utilizados em operações empresariais, especialmente em atividades de construção, fundações, manutenção e logística.

### Modelagem

```text
Equipamento
├── id
├── nome
├── modelo
├── fabricante
├── status
├── horimetro
├── motor
├── dataUltimaManutencao
├── horimetroUltimaManutencao
├── intervaloManutencaoDias
└── intervaloManutencaoHoras
```

### Herança e composição

```mermaid
classDiagram
    Equipamento <|-- Perfuratriz
    Equipamento <|-- Caminhao
    Equipamento --> Motor
    Equipamento --> StatusEquipamento

    class Equipamento {
        Long id
        String nome
        String modelo
        String fabricante
        Double horimetro
        atualizarHorimetro()
        registrarManutencao()
        calcularHorasTrabalhadas()
        calcularHorasRestantes()
        calcularProximaManutencao()
        isManutencaoPendente()
    }

    class Perfuratriz
    class Caminhao
    class Motor

    class StatusEquipamento {
        <<enumeration>>
        ATIVO
        INATIVO
        EM_MANUTENCAO
    }
```

### Conceitos aplicados

- Classes e objetos.
- Encapsulamento.
- Construtores.
- Herança.
- Polimorfismo.
- Composição.
- Enums.
- Sobrescrita de métodos.
- Identidade de entidades.
- Validação de argumentos.
- Encapsulamento das regras de negócio.

---

## 7. Regras de negócio

### Controle de horímetro

- Valores negativos de horímetro devem ser rejeitados.
- O novo horímetro não pode ser menor que o horímetro atual.
- Atualizações inválidas devem preservar o valor anterior.
- As validações pertencem à entidade de domínio.

Exemplo:

| Horímetro atual | Novo horímetro | Resultado |
|---:|---:|---|
| 1.250 h | 1.500 h | Atualização permitida |
| 1.250 h | 1.265 h | Atualização permitida |
| 1.250 h | 500 h | Atualização rejeitada |

Atualizações inválidas são representadas pela exceção:

```java
InvalidHourMeterException
```

### Controle de identidade

- Equipamentos possuem identificadores utilizados nas operações do repositório.
- O cadastro pode impedir a sobrescrita de IDs existentes.
- Equipamentos inexistentes podem ser tratados com Optional ou exceções específicas.
- A igualdade entre objetos foi explorada através de equals() e hashCode().

### Controle de status

Os estados são representados pelo enum:

```java
public enum StatusEquipamento {
    ATIVO,
    INATIVO,
    EM_MANUTENCAO
}
```

As alterações de estado são responsabilidade dos comportamentos da entidade.

---

## 8. Collections Framework

Utilização das principais estruturas de dados disponibilizadas pelo Java.

### Arrays

Utilizados para compreender armazenamento indexado e estruturas de tamanho fixo.

### List e ArrayList

Utilizados para armazenar sequências de equipamentos.

```java
List<Equipamento> equipamentos = new ArrayList<>();
```

Operações estudadas:

- add()
- get()
- set()
- remove()
- contains()
- size()

### Set e HashSet

Utilizados para estudar unicidade e igualdade entre objetos.

```java
Set<Equipamento> equipamentos = new HashSet<>();
```

Conceitos relacionados:

- equals()
- hashCode()
- Identidade.
- Unicidade.
- Hashing.

### Map e HashMap

Utilizados inicialmente para associar identificadores aos equipamentos.

```java
Map<Long, Equipamento> equipamentos = new HashMap<>();
```

Operações estudadas:

- put()
- get()
- remove()
- containsKey()
- containsValue()
- keySet()
- values()
- entrySet()

### ConcurrentHashMap

Introduzido durante os experimentos de concorrência para permitir operações concorrentes seguras na estrutura do mapa.

```java
Map<Long, Equipamento> equipamentos =
        new ConcurrentHashMap<>();
```

Operações estudadas:

- putIfAbsent()
- computeIfAbsent()
- merge()
- getOrDefault()

A segurança da estrutura do mapa não garante automaticamente a segurança dos objetos armazenados.

---

## 9. Manipulação de dados e programação funcional

### Strings

- String.
- Imutabilidade.
- StringBuilder.
- StringBuffer.
- Concatenação.
- Formatação de informações.

### Wrapper Classes

- Integer.
- Long.
- Double.
- Boolean.
- Autoboxing.
- Unboxing.

### BigDecimal

Estudo de representação e operações decimais, especialmente para cenários que exigem precisão monetária.

### Optional

Utilizado para representar explicitamente a presença ou ausência de valores.

Operações estudadas:

- Optional.of()
- Optional.ofNullable()
- isPresent()
- ifPresent()
- map()
- orElse()
- orElseThrow()

### Interfaces funcionais

| Interface | Responsabilidade |
|---|---|
| Function | Transforma um valor em outro |
| BiFunction | Recebe dois valores e produz um resultado |
| Supplier | Fornece um valor sob demanda |
| Consumer | Consome um valor |
| Predicate | Avalia uma condição |
| Runnable | Representa uma tarefa sem retorno |
| Callable | Representa uma tarefa com retorno |

### Stream API

Utilizada para consulta, transformação e processamento de coleções.

Operações estudadas:

- filter()
- map()
- sorted()
- count()
- forEach()
- toList()
- mapToDouble()
- sum()

Conceitos complementares:

- Expressões lambda.
- Method References.
- Comparator.
- Operações intermediárias.
- Operações terminais.
- Programação declarativa.

---

## 10. Repositório genérico em memória

Implementação de um repositório utilizando Generics, Bounded Generics, Optional, Stream API e estruturas concorrentes.

```java
public class Repository<T extends Equipamento> {

    private final Map<Long, T> registros =
            new ConcurrentHashMap<>();

}
```

O repositório foi inicialmente implementado utilizando HashMap e posteriormente evoluído para ConcurrentHashMap após experimentos de escritas concorrentes.

### Funcionalidades

| Operação | Responsabilidade |
|---|---|
| save() | Inserir ou atualizar um equipamento |
| saveIfAbsent() | Cadastrar sem sobrescrever registros |
| saveOrThrow() | Cadastrar ou lançar exceção de duplicidade |
| findById() | Buscar equipamento utilizando Optional |
| findByIdOrThrow() | Buscar equipamento ou lançar exceção |
| findOrCreate() | Recuperar ou criar equipamento sob demanda |
| listAll() | Listar equipamentos |
| findByHours() | Filtrar por horímetro |
| findByStatus() | Filtrar por status |
| listByHour() | Ordenar por horímetro |
| remove() | Remover por identificador |
| findPendingMaintenance() | Consultar manutenções pendentes |
| listByNextMaintenance() | Ordenar por próxima manutenção |
| countPendingMaintenance() | Contar manutenções pendentes |

### Prevenção de duplicidade

```java
public boolean saveIfAbsent(T equipamento) {

    return registros.putIfAbsent(
            equipamento.getId(),
            equipamento
    ) == null;
}
```

### Cadastro com exceção personalizada

```java
public void saveOrThrow(T equipamento) {

    if (!saveIfAbsent(equipamento)) {

        throw new DuplicateEquipmentException(
                equipamento.getId()
        );
    }
}
```

### Consulta obrigatória

```java
public T findByIdOrThrow(Long id) {

    return findById(id)
            .orElseThrow(
                () -> new EquipmentNotFoundException(id)
            );
}
```

### Criação sob demanda

```java
public T findOrCreate(
        Long id, Function<Long, T> factory) {

    return registros.computeIfAbsent(id, factory);
}
```

### Conceitos aplicados

- Generics.
- Bounded Generics.
- Repository Pattern.
- Encapsulamento.
- Abstração de armazenamento.
- Stream API.
- Optional.
- Operações atômicas por chave.
- Thread Safety da estrutura de armazenamento.
- Custom Exceptions.
- DRY.

A persistência permanece em memória, preparando a evolução para Spring Data JPA e PostgreSQL.

---

## 11. Java Date and Time API

Estudo das APIs legadas e modernas de manipulação de datas.

### APIs estudadas

- Date.
- Calendar.
- LocalDate.
- LocalTime.
- LocalDateTime.
- OffsetDateTime.
- OffsetTime.
- ChronoUnit.
- DateTimeFormatter.

### Conceitos aplicados

- Imutabilidade.
- Comparação de datas.
- Manipulação de intervalos.
- Cálculo de períodos.
- Formatação de datas.
- Representação de horários com offset.
- Tratamento de datas ausentes utilizando Optional.

Exemplo de formatação:

```java
DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("dd/MM/yyyy");
```

---

## 12. Controle de manutenção preventiva

Implementação de mecanismos de acompanhamento da manutenção preventiva dos equipamentos.

### Funcionalidades

- Registro da última manutenção.
- Registro do horímetro da última manutenção.
- Cálculo das horas trabalhadas.
- Cálculo das horas restantes.
- Cálculo da próxima data de manutenção.
- Cálculo dos dias restantes.
- Identificação de manutenção pendente.
- Tratamento de equipamentos sem manutenção registrada.
- Filtragem de equipamentos.
- Ordenação por próxima manutenção.
- Contagem de manutenções pendentes.
- Geração de relatório operacional.

### Regras de manutenção

Para fins didáticos, a manutenção preventiva é considerada pendente quando:

- Não existe manutenção registrada.
- O intervalo de 30 dias é atingido.
- O intervalo de 500 horas é atingido.

Basta que um dos critérios aplicáveis seja atendido para que a manutenção seja considerada pendente.

### Exemplo

```text
RELATORIO DE MANUTENCAO PREVENTIVA
-----------------------------------
Equipamento: EM800/30
Horimetro Atual: 1250.0
Situacao: PENDENTE
-----------------------------------
Equipamento: SANY SR180
Horimetro Atual: 2500.0
Proxima manutencao: Sem Registro
Situacao: PENDENTE
-----------------------------------
Total de manutencoes pendentes: 2
```

### Conceitos aplicados

- LocalDate.
- ChronoUnit.
- DateTimeFormatter.
- Optional.
- Guard Clause.
- Operador ternário.
- Stream API.
- Comparator.
- StringBuilder.
- Encapsulamento de regras de negócio.

Os intervalos utilizados são ilustrativos e não representam especificações técnicas dos fabricantes.

---

## 13. Processamento concorrente e Thread Safety

Implementação de experimentos de concorrência aplicados ao domínio de equipamentos, explorando integridade de dados, processamento simultâneo e gerenciamento de tarefas.

### Funcionalidades desenvolvidas

- Execução concorrente de manutenção e monitoramento.
- Comparação entre execução sequencial e concorrente.
- Medição de intervalos com System.nanoTime().
- Simulação de Race Conditions.
- Identificação de Lost Updates.
- Proteção de atualizações concorrentes do horímetro.
- Implementação de contadores atômicos.
- Implementação didática de CAS.
- Cadastro concorrente de equipamentos.
- Prevenção atômica de duplicidade.
- Criação de objetos sob demanda.
- Acumulação de horas por equipamento.
- Gerenciamento de tarefas com ExecutorService.

### Thread e Runnable

Utilizados para compreender o gerenciamento básico de threads.

```java
Thread thread = new Thread(tarefa);

thread.start();
thread.join();
```

### Synchronized

Utilizado para proteger uma seção crítica durante atualizações concorrentes.

```java
public synchronized void incrementarHorimetro(
        double horas) {

    this.horimetro += horas;
}
```

### AtomicLong

Utilizado para implementar contadores concorrentes.

```java
private final AtomicLong contador =
        new AtomicLong(0);
```

### Compare-And-Set

Implementação didática de atualização atômica condicional.

```java
public void incrementarComCAS() {

    long valorAtual;
    long novoValor;

    do {

        valorAtual = contador.get();
        novoValor = valorAtual + 1;

    } while (!contador.compareAndSet(
            valorAtual, novoValor
    ));
}
```

### ConcurrentHashMap

Utilizado para permitir operações concorrentes seguras sobre o repositório em memória.

### Merge

Utilizado para acumulação atômica de horas por identificador.

```java
horasTrabalhadas.merge(
        id, horas, Double::sum
);
```

### ExecutorService

Utilizado para separar a submissão das tarefas do gerenciamento das threads.

```java
ExecutorService executor =
        Executors.newFixedThreadPool(2);

executor.execute(new MaintenanceTask(repository));
executor.execute(new MonitoringTask(repository));

executor.shutdown();
```

### Callable e Future

Conteúdos estudados para execução concorrente com retorno de valores e recuperação de resultados.

A validação prática completa desses mecanismos permanece como atividade futura.

### Resultados dos experimentos

| Experimento | Resultado observado |
|---|---:|
| Execução sequencial | 5,02 segundos |
| Execução concorrente | 3,01 segundos |
| Redução de tempo | 40,04% |
| Speedup aproximado | 1,67x |
| Incrementos concorrentes protegidos | 200.000 |
| Horímetro final protegido | 200.750 h |
| Contador atômico | 200.000 operações |
| Cadastro concorrente | 20.000 equipamentos |
| Controle de duplicidade | 1 registro preservado |
| Criação sob demanda | 1 execução da função |
| Acumulação atômica | 200.000 horas simuladas |
| Execução com ExecutorService | 3,02 segundos |

### Race Condition — antes e depois

| Execução | Sem synchronized | Com synchronized |
|---|---:|---:|
| 1 | 111.798 h | 200.750 h |
| 2 | 112.899 h | 200.750 h |
| 3 | 114.542 h | 200.750 h |

Os experimentos demonstraram a ocorrência de atualizações perdidas e a correção do problema específico através de exclusão mútua.

### Conceitos aplicados

- Concorrência.
- Execução sequencial.
- Thread Lifecycle.
- Runnable.
- start() e run().
- sleep() e join().
- Atomicidade.
- Visibilidade de memória.
- Race Condition.
- Lost Update.
- Mutual Exclusion.
- Granularidade de locks.
- Synchronized.
- AtomicLong.
- CAS.
- ConcurrentHashMap.
- Thread Pool.
- ExecutorService.

### Limitações

Os resultados representam experimentos educacionais executados em memória.

As medições de desempenho utilizam tarefas com períodos simulados de espera, não constituindo benchmarks de processamento intensivo de CPU.

A segurança de operações específicas não significa que toda a aplicação seja completamente thread-safe.

---

## 14. Debugging e tratamento de exceções

Estudo e implementação de mecanismos de identificação, representação, propagação e tratamento de falhas.

### Fundamentos estudados

- Checked Exceptions.
- Unchecked Exceptions.
- Hierarquia de exceções.
- try.
- catch.
- finally.
- throw.
- throws.
- Stack Trace.
- Propagação de exceções.
- Custom Exceptions.
- Exception Chaining.
- AutoCloseable.
- Try-with-resources.

### Debugging

Estudo dos recursos de depuração do IntelliJ IDEA:

- Breakpoints.
- Step Into.
- Step Over.
- Step Out.
- Resume Program.
- Variables.
- Call Stack.
- Evaluate Expression.

A validação visual completa dos recursos do debugger permanece como atividade prática complementar.

### Exceções personalizadas

| Exceção | Responsabilidade |
|---|---|
| InvalidHourMeterException | Identificar atualizações inválidas do horímetro |
| EquipmentNotFoundException | Identificar equipamentos não localizados |
| DuplicateEquipmentException | Identificar cadastros duplicados |
| RepositoryException | Contextualizar falhas preservando sua causa original |

### Hierarquia

```text
Throwable
└── Exception
    └── RuntimeException
        ├── IllegalArgumentException
        │   └── InvalidHourMeterException
        ├── EquipmentNotFoundException
        ├── DuplicateEquipmentException
        └── RepositoryException
```

### InvalidHourMeterException

```java
public class InvalidHourMeterException
        extends IllegalArgumentException {

    public InvalidHourMeterException(String message) {

        super(message);
    }
}
```

### EquipmentNotFoundException

```java
public class EquipmentNotFoundException
        extends RuntimeException {

    public EquipmentNotFoundException(Long id) {

        super("Equipamento não encontrado. ID: " + id);
    }
}
```

### DuplicateEquipmentException

```java
public class DuplicateEquipmentException
        extends RuntimeException {

    public DuplicateEquipmentException(Long id) {

        super("Equipamento já cadastrado. ID: " + id);
    }
}
```

### Objetivos arquiteturais

- Representar falhas com precisão semântica.
- Evitar exceções excessivamente genéricas.
- Permitir tratamentos específicos.
- Preservar as regras de domínio.
- Propagar falhas entre camadas.
- Evitar a supressão silenciosa de exceções.

---

## 15. Service Layer e Dependency Injection

Introdução de uma camada de serviço responsável pela coordenação das operações relacionadas ao domínio de equipamentos.

### Fluxo de execução

```mermaid
sequenceDiagram
    participant M as Main
    participant S as EquipmentService
    participant R as Repository
    participant E as Equipamento

    M->>S: atualizarHorimetro(id, horas)
    S->>R: findByIdOrThrow(id)
    R-->>S: Equipamento
    S->>E: atualizarHorimetro(horas)

    alt Horimetro valido
        E-->>S: Atualizacao concluida
        S-->>M: Sucesso
    else Horimetro invalido
        E-->>S: InvalidHourMeterException
        S-->>M: Propagacao da excecao
    end
```

### EquipmentService

Responsável por coordenar operações de cadastro, consulta, manutenção e atualização de equipamentos.

```java
public class EquipmentService {

    private final Repository<Equipamento> repository;

    public EquipmentService(
            Repository<Equipamento> repository) {

        this.repository = repository;
    }

    public void cadastrar(Equipamento equipamento) {

        repository.saveOrThrow(equipamento);
    }

    public Equipamento buscarPorId(Long id) {

        return repository.findByIdOrThrow(id);
    }

    public void atualizarHorimetro(
            Long id, double novoHorimetro) {

        Equipamento equipamento = buscarPorId(id);

        equipamento.atualizarHorimetro(novoHorimetro);
    }
}
```

### Operações disponibilizadas

- cadastrar()
- buscarPorId()
- atualizarHorimetro()
- registrarManutencao()
- listarTodos()
- contarManutencoesPendentes()

### Dependency Injection

O repositório é recebido externamente através do construtor.

Essa abordagem permite:

- Compartilhar dependências.
- Reduzir a responsabilidade pela criação de objetos.
- Facilitar a evolução da arquitetura.
- Preparar a aplicação para testes automatizados.
- Preparar a integração futura com Spring Boot.

### Resultados da validação

```text
TESTE SERVICE LAYER

Horimetro atualizado: 1500.0

Erro: O novo horimetro nao pode ser menor
      que o horimetro atual

Erro: Equipamento nao encontrado, ID: 999

Erro: Equipamento ja cadastrado. ID: 1

Horimetro final: 1500.0
Total de equipamentos: 1
```

### Cenários validados

| Cenário | Resultado |
|---|---|
| Cadastro válido | Sucesso |
| Atualização válida do horímetro | Sucesso |
| Atualização inválida | Exceção capturada |
| Consulta de ID inexistente | Exceção capturada |
| Cadastro duplicado | Exceção capturada |
| Preservação do horímetro | Validado |
| Preservação do registro original | Validado |

---

## 16. Exception Chaining

Implementação do encadeamento de exceções para preservar a causa original de uma falha.

### RepositoryException

```java
public class RepositoryException
        extends RuntimeException {

    public RepositoryException(
            String message, Throwable cause) {

        super(message, cause);
    }
}
```

### Encadeamento

```java
catch (SQLException e) {

    throw new RepositoryException(
            "Nao foi possivel consultar os equipamentos",
            e
    );
}
```

### Resultado validado

```text
TESTE EXCEPTION CHAINING

Tipo de erro: RepositoryException

Mensagem:
Nao foi possivel consultar os equipamentos.

Tipo da causa: SQLException

Causa original:
Falha de conexao com o banco de dados
```

### Benefícios

- Preservação da causa original.
- Contextualização de falhas.
- Facilidade de diagnóstico.
- Separação entre falhas técnicas e mensagens da aplicação.
- Preparação para integração com mecanismos de logging.

A SQLException utilizada neste experimento é simulada. Não existe conexão real com banco de dados nesta etapa.

---

## 17. Gerenciamento automático de recursos

Implementação de Try-with-resources utilizando a interface AutoCloseable.

### DatabaseConnection

Classe didática utilizada para representar o ciclo de vida de um recurso externo.

```java
public class DatabaseConnection
        implements AutoCloseable {

    public DatabaseConnection() {

        System.out.println("Conexao aberta.");
    }

    public void executarConsulta() {

        System.out.println("Executando consulta.");
    }

    @Override
    public void close() {

        System.out.println("Conexao encerrada.");
    }
}
```

### Utilização

```java
try (DatabaseConnection connection =
             new DatabaseConnection()) {

    connection.executarConsulta();

} catch (Exception e) {

    System.out.println("Erro: " + e.getMessage());
}
```

### Cenário de falha validado

```text
TESTE TRY WITH RESOURCES

Conexao aberta.
Executando consulta.
Conexao encerrada.
Erro: Falha ao executar consulta
Operacao finalizada.
```

O experimento demonstrou que o método close() foi executado automaticamente antes do tratamento da exceção.

### Conceitos aplicados

- AutoCloseable.
- Gerenciamento do ciclo de vida.
- Resource Management.
- Try-with-resources.
- Prevenção de Resource Leaks.
- Tratamento de falhas durante a utilização de recursos.

A classe representa uma simulação didática, sem conexão efetiva com banco de dados.

---

## 18. Roadmap de desenvolvimento

### Fundamentos de Java

- [x] Sintaxe e estruturas de controle
- [x] Classes e objetos
- [x] Encapsulamento
- [x] Construtores
- [x] Herança
- [x] Polimorfismo
- [x] Composição
- [x] Interfaces
- [x] Enums
- [x] Sobrescrita de métodos
- [x] Arrays
- [x] Wrapper Classes
- [x] Autoboxing e Unboxing
- [x] equals() e hashCode()
- [x] String
- [x] StringBuilder
- [x] StringBuffer
- [x] BigDecimal
- [x] Guard Clause
- [x] Operador ternário

### Collections e Generics

- [x] List
- [x] ArrayList
- [x] Set
- [x] HashSet
- [x] Map
- [x] HashMap
- [x] Generics
- [x] Bounded Generics
- [x] Repositório genérico
- [x] ConcurrentHashMap

### Programação funcional

- [x] Optional
- [x] Lambdas
- [x] Streams
- [x] Method References
- [x] Comparator
- [x] Function
- [x] BiFunction
- [x] Supplier
- [x] Consumer
- [x] Predicate
- [x] Optional.orElseThrow()

### Date and Time API

- [x] Date
- [x] Calendar
- [x] LocalDate
- [x] LocalTime
- [x] LocalDateTime
- [x] OffsetDateTime
- [x] OffsetTime
- [x] ChronoUnit
- [x] DateTimeFormatter
- [x] Controle de manutenção preventiva

### Concorrência

- [x] Thread
- [x] Runnable
- [x] Thread Lifecycle
- [x] start() e run()
- [x] sleep() e join()
- [x] System.nanoTime()
- [x] Race Condition
- [x] Lost Update
- [x] Synchronized
- [x] AtomicLong
- [x] Compare-And-Set
- [x] ConcurrentHashMap
- [x] putIfAbsent()
- [x] computeIfAbsent()
- [x] merge()
- [x] ExecutorService
- [x] Fundamentos de Thread Pool
- [x] Fundamentos de Callable e Future
- [ ] Validação prática de Callable e Future
- [ ] CompletableFuture
- [ ] ReentrantLock
- [ ] Semaphore
- [ ] Deadlock
- [ ] Starvation
- [ ] ThreadPoolExecutor
- [ ] Backpressure
- [ ] Virtual Threads

### Debugging e exceções

- [x] Checked Exceptions
- [x] Unchecked Exceptions
- [x] try, catch e finally
- [x] throw e throws
- [x] Hierarquia de exceções
- [x] Custom Exceptions
- [x] Propagação de exceções
- [x] Stack Trace
- [x] Exception Chaining
- [x] AutoCloseable
- [x] Try-with-resources
- [x] Fundamentos de Debugging
- [ ] Validação visual completa pelo Debugger
- [ ] Suppressed Exceptions
- [ ] Estratégias de recuperação de falhas
- [ ] Tratamento global de exceções

### Engenharia e arquitetura de software

- [x] Repository Pattern
- [x] Service Layer Pattern
- [x] Dependency Injection manual
- [x] Separation of Concerns
- [x] Encapsulamento de regras de negócio
- [x] DRY
- [ ] SOLID
- [ ] Design Patterns
- [ ] Clean Code
- [ ] Clean Architecture
- [ ] Hexagonal Architecture
- [ ] Domain-Driven Design
- [ ] CQRS
- [ ] Domain Events
- [ ] Modular Monolith
- [ ] Event-Driven Architecture
- [ ] Transactional Outbox
- [ ] Saga Pattern
- [ ] Idempotência
- [ ] Architecture Decision Records

### Testes e qualidade

- [ ] JUnit 5
- [ ] Mockito
- [ ] Testes unitários
- [ ] Testes de integração
- [ ] Testcontainers
- [ ] Testes de concorrência
- [ ] Cobertura de código
- [ ] JaCoCo
- [ ] SonarQube
- [ ] Refatoração dos experimentos do Main

### Spring Framework

- [ ] Spring Boot
- [ ] Spring Core
- [ ] Spring Web
- [ ] Spring Data JPA
- [ ] Bean Validation
- [ ] Spring Security
- [ ] Spring Actuator
- [ ] Spring AI
- [ ] APIs REST
- [ ] DTOs
- [ ] OpenAPI e Swagger
- [ ] Tratamento global com Controller Advice

### Banco de dados

- [ ] SQL
- [ ] PostgreSQL
- [ ] JDBC
- [ ] JPA
- [ ] Hibernate
- [ ] Flyway
- [ ] Transações
- [ ] ACID
- [ ] Rollback
- [ ] Controle de concorrência
- [ ] Optimistic Locking
- [ ] Pessimistic Locking
- [ ] Connection Pooling

### Segurança

- [ ] Autenticação
- [ ] Autorização
- [ ] Spring Security
- [ ] JWT
- [ ] OAuth 2.0
- [ ] OpenID Connect
- [ ] Controle de acesso
- [ ] OWASP

### Infraestrutura e DevOps

- [ ] Docker
- [ ] Docker Compose
- [ ] GitHub Actions
- [ ] CI/CD
- [ ] Gerenciamento de configurações
- [ ] Gerenciamento de secrets
- [ ] Health Checks
- [ ] Kubernetes

### Mensageria e integrações

- [ ] RabbitMQ
- [ ] Apache Kafka
- [ ] Redis
- [ ] OpenFeign
- [ ] HTTP Client
- [ ] Webhooks
- [ ] Retry
- [ ] Circuit Breaker
- [ ] Timeout
- [ ] Rate Limiting
- [ ] Resilience4j
- [ ] Dead Letter Queue
- [ ] Processamento assíncrono
- [ ] Consistência eventual

### Observabilidade

- [ ] SLF4J
- [ ] Logback
- [ ] Logs estruturados
- [ ] Correlation ID
- [ ] Distributed Tracing
- [ ] Spring Actuator
- [ ] Micrometer
- [ ] OpenTelemetry
- [ ] Prometheus
- [ ] Grafana

### Inteligência Artificial

- [ ] Spring AI
- [ ] Integração com LLMs
- [ ] Prompt Engineering
- [ ] Structured Output
- [ ] Function Calling
- [ ] Embeddings
- [ ] Vector Database
- [ ] RAG
- [ ] AI Agents
- [ ] Guardrails
- [ ] Avaliação de respostas de IA
- [ ] IA aplicada a operações empresariais

---

## 19. Estratégia de evolução

```mermaid
flowchart TD
    A[Fundamentos de Java] --> B[Orientacao a Objetos]
    B --> C[Collections e Generics]
    C --> D[Programacao Funcional]
    D --> E[Date and Time API]
    E --> F[Concorrencia]
    F --> G[Tratamento de Excecoes]
    G --> H[Testes Automatizados]
    H --> I[Spring Boot e APIs REST]
    I --> J[PostgreSQL e Persistencia]
    J --> K[Seguranca]
    K --> L[Arquitetura de Software]
    L --> M[Docker e DevOps]
    M --> N[Mensageria e Integracoes]
    N --> O[Observabilidade]
    O --> P[Inteligencia Artificial]
```

A sequência poderá ser ajustada conforme a evolução dos estudos e dos conteúdos apresentados no bootcamp.

Cada etapa segue uma metodologia de aprendizado:

1. Estudo teórico.
2. Revisão conceitual.
3. Implementação prática.
4. Simulação de problemas.
5. Investigação de causas.
6. Implementação de soluções.
7. Validação dos resultados.
8. Atualização da documentação.
9. Versionamento do código.

---

## 20. Como executar o projeto

### Pré-requisitos

- Java 21 ou ambiente compatível com a configuração do projeto.
- Maven.
- Git.

### Clonar o repositório

```bash
git clone https://github.com/AlcidesThiago2016/java-enterprise-lab.git
```

### Acessar o diretório

```bash
cd java-enterprise-lab
```

### Verificar a versão do Java

```bash
java -version
```

### Verificar a versão do Maven

```bash
mvn -version
```

### Compilar o projeto

```bash
mvn clean package
```

### Executar a aplicação

```bash
java -cp target/classes br.com.alcidesthiago.enterprise.Main
```

Também é possível executar a classe Main diretamente pelo IntelliJ IDEA.

---

## 21. Qualidade e validação

Até o momento, os experimentos foram validados manualmente através da execução da aplicação e da comparação entre resultados esperados e observados.

Os principais cenários incluem:

- Cadastro de equipamentos.
- Consultas e filtragens.
- Controle de manutenção.
- Atualizações de horímetro.
- Operações concorrentes.
- Integridade de contadores.
- Controle de duplicidade.
- Propagação de exceções.
- Preservação das causas originais.
- Gerenciamento automático de recursos.

A introdução de testes automatizados será uma das próximas etapas do laboratório.

### Limitações atuais

- Persistência exclusivamente em memória.
- Ausência de banco de dados real.
- Ausência de API REST.
- Ausência de autenticação e autorização.
- Ausência de testes automatizados.
- Experimentos concentrados parcialmente na classe Main.
- Ausência de mecanismos transacionais reais.
- Thread Safety limitada às operações especificamente protegidas.
- Infraestrutura externa simulada.
- Ausência de observabilidade estruturada.

Essas limitações são intencionais nesta etapa de aprendizagem e serão tratadas progressivamente.

---

## 22. Contexto de aprendizagem

O projeto integra uma jornada de desenvolvimento profissional voltada à engenharia de software e ao desenvolvimento backend empresarial.

Os conteúdos são estudados de forma incremental, incluindo conhecimentos apresentados no bootcamp Itaú — Java com Inteligência Artificial da DIO, complementados por experimentos práticos e estudos de arquitetura.

Os exemplos são inspirados em problemas reais encontrados em ambientes empresariais, especialmente nas áreas de equipamentos, logística, manutenção, estoque e operações.

O objetivo não é apenas conhecer a sintaxe da linguagem, mas compreender os problemas que cada tecnologia resolve, suas limitações e os critérios para sua aplicação.

---

## 23. Autor

**Alcides Thiago**

Estudos direcionados ao desenvolvimento backend, engenharia de software, arquitetura de aplicações empresariais, sistemas distribuídos e inteligência artificial aplicada.

GitHub: [AlcidesThiago2016](https://github.com/AlcidesThiago2016)

---

**Java Enterprise Lab — aprendizado incremental, engenharia de software e aplicação prática em cenários empresariais.**