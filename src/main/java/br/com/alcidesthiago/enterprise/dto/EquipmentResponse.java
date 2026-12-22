package br.com.alcidesthiago.enterprise.dto;

import br.com.alcidesthiago.enterprise.equipamento.StatusEquipamento;

public record EquipmentResponse (
    Long id,
    String nome,
    String modelo,
    String fabricante,
    double horimetro,
    StatusEquipamento status
) {}