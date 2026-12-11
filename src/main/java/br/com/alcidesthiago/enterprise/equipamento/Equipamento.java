package br.com.alcidesthiago.enterprise.equipamento;

import br.com.alcidesthiago.enterprise.exception.InvalidHourMeterException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Optional;

public class Equipamento {

    private Long id;
    private String nome;
    private String modelo;
    private String fabricante;
    private StatusEquipamento status;
    private Double horimetro;
    private Double horimetroUltimaManutencao;
    private Motor motor;
    private LocalDate dataUltimaManutencao;
    private int intervaloManutencaoDias = 30;
    private double intervaloManutencaoHoras = 500.;


    public Equipamento(Long id, String nome, String modelo, String fabricante, Double horimetro) {
        this(id, nome, modelo, fabricante, horimetro, null);
    }

    public Equipamento(Long id, String nome, String modelo, String fabricante, Double horimetro, Motor motor) {

        if (horimetro <= 0) {
            throw new IllegalArgumentException("Horímetro não pode ser negativo");
        }

        this.id = id;
        this.nome = nome;
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.status = StatusEquipamento.ATIVO;
        this.horimetro = horimetro;
        this.motor = motor;
    }
    
    public void ativar() {
        this.status = StatusEquipamento.ATIVO;
    }

    public void inativar() {
        this.status = StatusEquipamento.INATIVO;
    }

    public void enviarParaManutencao() {
        this.status = StatusEquipamento.EM_MANUTENCAO;
    }

    public void atualizarHorimetro(double novoHorimetro) {
        if (novoHorimetro < this.horimetro) {
            throw new InvalidHourMeterException(
                "O novo horímetro não pode ser menor que o horímetro atual"
            );
        }
        this.horimetro = novoHorimetro;
    }
    
    public void registrarManutencao(){
        this.horimetroUltimaManutencao = this.horimetro;
        this.dataUltimaManutencao = LocalDate.now();
    }

    void atualizarHorimetro(int novaLeitura){
        if(novaLeitura >= horimetro){
            System.out.println("Leitura Aceita");
        }
        horimetro = (double) novaLeitura;
    }
    
    public Optional<LocalDate> calcularProximaManutencao(){
        return  Optional.ofNullable(this.dataUltimaManutencao)
            .map(data -> data.plusDays(intervaloManutencaoDias));
    }
    
    public Optional<Long> calcularDiasRestantes(){
        return calcularProximaManutencao()
            .map(data -> ChronoUnit.DAYS.between(
                LocalDate.now(),
                data
            ));
    }
    
    public double calcularHorasTrabalhadas(){
        return horimetro - horimetroUltimaManutencao;
    }
    
    public double calcularHorasRestantes(){
        return intervaloManutencaoHoras - calcularHorasTrabalhadas();
    }
    
    public boolean isManutencaoPendente(){
        
        if (!possuiManutencaoRegistrada()){
            return true;
        }
        
        return calcularDiasRestantes().orElseThrow() <= 0 || calcularHorasRestantes() <= 0;
    }
    
    public boolean possuiManutencaoRegistrada(){
        return dataUltimaManutencao != null;
    }

    public String descricaoOperacional(){
        return "Equipamento de operação";
    }
    
    public synchronized void incrementarHorimetro(double horas){
        this.horimetro += horas;
    }

    public void instalarMotor(Motor motor) {
        this.motor = motor;
    }
    
    public Double getHorimetroUltimaManutencao() {
        return horimetroUltimaManutencao;
    }

    public Motor getMotor() {
        return motor;
    }

    public String getNome() {
        return nome;
    }

    public double getHorimetro() {
        return horimetro;
    }

    public StatusEquipamento getStatus() {
        return status;
    }

    public Long getId() {
        return id;
    }
    
    public LocalDate getDataUltimaManutencao() {
        return  dataUltimaManutencao;
    }

    @Override
    public boolean equals(Object o) {
       if (this == o) {
           return  true;
       }
       
       if(o == null || getClass() != o.getClass()) {
           return  false;
       }
       
       Equipamento that = (Equipamento) o;
       
       return Objects.equals(id, that.id);
    }
    
    @Override
    public int hashCode() {
        return  Objects.hash(id);
    }
}
