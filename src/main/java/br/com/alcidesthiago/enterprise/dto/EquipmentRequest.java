package br.com.alcidesthiago.enterprise.dto;

public record EquipmentRequest (
    Long id,
    String nome,
    String modelo,
    String fabricante,
    double horimetro
) {}
  

