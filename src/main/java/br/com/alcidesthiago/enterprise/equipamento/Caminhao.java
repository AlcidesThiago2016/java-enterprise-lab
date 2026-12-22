package br.com.alcidesthiago.enterprise.equipamento;

import br.com.alcidesthiago.enterprise.operacao.OperacaoTransporte;

public class Caminhao extends Equipamento implements OperacaoTransporte {

    public Caminhao(
        Long id,
        String nome,
        String modelo,
        String fabricante,
        Double horimetro
    ){
        super(id, nome, modelo, fabricante, horimetro);
    }

    @Override
    public String descricaoOperacional(){
        return "Veiculo utilizado para transporte";
    }

    @Override
    public String simularTransporte() {
        return getNome() + " - Transportando materiais";
    }
}