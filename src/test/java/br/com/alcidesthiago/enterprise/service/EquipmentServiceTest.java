package br.com.alcidesthiago.enterprise.service;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import br.com.alcidesthiago.enterprise.exception.EquipmentNotFoundException;
import br.com.alcidesthiago.enterprise.repository.EquipmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipmentServiceTest {
    
    @Mock
    private EquipmentRepository<Equipamento> repository;
    
    private EquipmentService service;
    
    private Equipamento equipamento;
    
    @BeforeEach
    void setUp() {
        
        service = new EquipmentService(repository);
        
        equipamento = new Equipamento(
            1L,
            "EM800/30",
            "EM800",
            "CZM",
            1000.0
        );
    }
    
    @Test
    void deveCadastrarEquipamento(){
        
        service.cadastrar(equipamento);
        
        verify(repository).saveOrThrow(equipamento);
    }

    @Test
    void deveAtualizarHorimetroDoEquipamento() {

        // Arrange
        when(repository.findByIdOrThrow(1L))
            .thenReturn(equipamento);

        // Act
        service.atualizarHorimetro(1L, 1500.0);

        // Assert
        assertEquals(
            1500.0,
            equipamento.getHorimetro(),
            0.0001
        );

        verify(repository).findByIdOrThrow(1L);
    }

    @Test
    void deveLancarExcecaoAoBuscarEquipamentoInexistente() {

        // Arrange
        when(repository.findByIdOrThrow(999L))
            .thenThrow(new EquipmentNotFoundException(999L));

        // Act e Assert
        assertThrows(
            EquipmentNotFoundException.class,
            () -> service.buscarPorId(999L)
        );

        verify(repository).findByIdOrThrow(999L);
    }
}
