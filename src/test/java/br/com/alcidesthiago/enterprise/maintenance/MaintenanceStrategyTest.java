package br.com.alcidesthiago.enterprise.maintenance;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MaintenanceStrategyTest {
    
    static Stream<Arguments> estrategias() {
        return Stream.of(
            Arguments.of(
                new StandardMaintenanceStrategy(),
                200.0,
                false
            ),
            Arguments.of(
                new DrillingMaintenanceStrategy(),
                200.0,
                false
            ),
            Arguments.of(
                new TruckMaintenanceStrategy(),
                -50.0,
                true
            ),
            Arguments.of(
                new GeneratorMaintenanceStrategy(),
                -100.0,
                true
            )
        );
    }
    
    @ParameterizedTest
    @MethodSource("estrategias")
    void deveValidarPoliticaDeManutencao(
        MaintenanceStrategy strategy,
        double horasRestantesEsperadas,
        boolean manutencaoPendenteEsperada){

        Equipamento equipamento = new Equipamento(
            1L,
            "Equipamento Teste",
            "Modelo Teste",
            "Fabricante Teste",
            1000.0,
            strategy
        );
        
        equipamento.registrarManutencao();
        
        equipamento.atualizarHorimetro(1300.0);
        
        assertEquals(
            horasRestantesEsperadas,
            equipamento.calcularHorasRestantes(),
            0000.1
        );
        
        assertEquals(
            manutencaoPendenteEsperada,
            equipamento.isManutencaoPendente(),
            "Falha na estratégia: "
                + strategy.getClass().getSimpleName()
        );
    }
}
