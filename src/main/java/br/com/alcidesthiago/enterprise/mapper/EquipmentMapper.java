package br.com.alcidesthiago.enterprise.mapper;

import br.com.alcidesthiago.enterprise.dto.EquipmentRequest;
import br.com.alcidesthiago.enterprise.dto.EquipmentResponse;
import br.com.alcidesthiago.enterprise.equipamento.Equipamento;

public class EquipmentMapper {
    
    private EquipmentMapper() {}
    
    public static Equipamento toEntity(EquipmentRequest request){
        return new Equipamento(
            request.id(),
            request.nome(),
            request.modelo(),
            request.fabricante(),
            request.horimetro()
        );
    }
    
    public static EquipmentResponse toResponse(Equipamento equipamento) {
        return  new EquipmentResponse(
            equipamento.getId(),
            equipamento.getNome(),
            equipamento.getModelo(),
            equipamento.getFabricante(),
            equipamento.getHorimetro(),
            equipamento.getStatus()
        );
    }
}
