package br.com.alcidesthiago.enterprise.repository;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import br.com.alcidesthiago.enterprise.exception.EquipmentNotFoundException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class EquipmentRepositoryTest {
    
    static Stream<Arguments> repositorios(){
        
        return Stream.of(
            Arguments.of(
                "ConcurrentHashMap",
                new Repository<Equipamento>()
            ),
            Arguments.of(
                "ArrayList",
                new ListEquipmentRepository<Equipamento>()
            )
        );
    }
    
    private Equipamento criarEquipamento(
        Long id, String nome){
        
        return new Equipamento(
            id,
            nome,
            "EM800/30",
            "CZM",
            1000.0
        );
    }
    
    @ParameterizedTest(name = "{0}")
    @MethodSource("repositorios")
    void deveCadastrarEBuscarEquipamento(
        String nomeRepositorio,
        EquipmentRepository<Equipamento> repository) {
        
        Equipamento equipamento = 
            criarEquipamento(1L, "EM800/30");
        
        repository.saveOrThrow(equipamento);
        
        Equipamento encontrado = repository.findByIdOrThrow(1L);
        
        assertNotNull(encontrado);
        
        assertEquals(
            "EM800/30",
            repository.findByIdOrThrow(1L).getNome()
        );
    }
    
    @ParameterizedTest(name = "{0}")
    @MethodSource("repositorios")
    void deveLancarExcecaoAoBuscarIdInexistente(
        String nomeRepositorio,
        EquipmentRepository<Equipamento> repository){
        
        assertThrows(
            EquipmentNotFoundException.class,
            () -> repository.findByIdOrThrow(999L),
            "Falha no repositório: " + nomeRepositorio
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("repositorios")
    void deveContarManutencoesPendentes(
        String nomeRepositorio,
        EquipmentRepository<Equipamento> repository){
        
        Equipamento pendente = 
            criarEquipamento(1L, "EM800/30");
        
        Equipamento emDia =
            criarEquipamento(2L, "EM800/31");
        
        emDia.registrarManutencao();
        
        repository.saveOrThrow(pendente);
        repository.saveOrThrow(emDia);
        
        long total = repository.countPendingMaintenance();
        
        assertEquals(1L, total);
    }
}
