package br.com.alcidesthiago.enterprise.equipamento;

import br.com.alcidesthiago.enterprise.exception.InvalidHourMeterException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class EquipamentoTest {
    
    private Equipamento equipamento;
    
    @BeforeEach
    void setUp() {
        
        equipamento = new Equipamento(
            1L,
            "EM800/30",
            "EM800",
            "CZM",
            1000.0
        );
    }

    @Test
    void deveAtualizarHorimetroComValorValido() {
        
        // Act
        equipamento.atualizarHorimetro(1500.0);

        // Assert
        assertEquals(1500.0, equipamento.getHorimetro(), 0.0001);
    }

    @Test
    void deveRejeitarHorimetroInferiorAoAtual() {

        // Arrange
        assertEquals(1000.0, equipamento.getHorimetro(), 0.0001);

        // Act e Assert
        assertThrows(
            InvalidHourMeterException.class,
            () -> equipamento.atualizarHorimetro(900.0)
        );

        // Assert - preservação do estado
        assertEquals(
            1000.0,
            equipamento.getHorimetro(),
            0.0001
        );
    }
    
    @Test
    void deveConsiderarPendenteSemManutencaoRegistrada(){
        
        assertTrue(equipamento.isManutencaoPendente());
    }
    
    @Test
    void naoDeveConsiderarPendenteAposManutencao() {
        
        equipamento.registrarManutencao();
        assertFalse(equipamento.isManutencaoPendente());
    }

    @Test
    void deveConsiderarPendenteAoAtingirLimiteDeHoras(){
        
        equipamento.registrarManutencao();
        equipamento.atualizarHorimetro(1500.0);
        assertTrue(equipamento.isManutencaoPendente());
    }

    @Test
    void deveRejeitarEquipamentoComHorimetroNegativo(){
        
        assertThrows(
            IllegalArgumentException.class,
            () -> new Equipamento(
                1L,
                "EM800/30",
                "EM800",
                "CZM",
                -100.0
            )
        );
    }
    
    @ParameterizedTest
    @CsvSource({
        "0.0, 500.0, false",
        "499.0, 1.0, false",
        "500.0, 0.0, true",
        "501.0, -1.0, true"
    })
    void deveValidarLimitesDeManutencao(
        double horasTrabalhadas,
        double horasRestantesEspereradas,
        boolean manutencaoPendenteEsperada){
        
        equipamento.registrarManutencao();
        
        double novoHorimetro = equipamento.getHorimetro() + horasTrabalhadas;
        
        equipamento.atualizarHorimetro(novoHorimetro);
        
        assertEquals(
            horasRestantesEspereradas,
            equipamento.calcularHorasRestantes(),
            0.001
        );
        
        assertEquals(
            manutencaoPendenteEsperada,
            equipamento.isManutencaoPendente()
        );
    }
}