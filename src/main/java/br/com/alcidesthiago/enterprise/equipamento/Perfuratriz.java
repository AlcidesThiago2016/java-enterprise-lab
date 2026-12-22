package br.com.alcidesthiago.enterprise.equipamento;

import br.com.alcidesthiago.enterprise.operacao.OperacaoPerfuracao;

public class Perfuratriz extends Equipamento implements OperacaoPerfuracao {

    public Perfuratriz(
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
        return "Equipamento utilizado para perfuração";
    }

    @Override
    public String simularPerfuracao() {
        return getNome() + "- Executando Perfuração";
    }
}
