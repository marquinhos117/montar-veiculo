package com.montadora;

public class Diretor {
    private BuilderVeiculo builder;

    public Diretor(BuilderVeiculo builder) {
        this.builder = builder;
    }

    public void setBuilder(BuilderVeiculo builder) {
        this.builder = builder;
    }

    public void montarVeiculo() {
        System.out.println("Iniciando montagem na fabrica...");
        // O processo de montagem segue a ordem especificada: motor -> transmissao -> pintura -> rodas
        builder.buildMotor();
        builder.buildTransmissao();
        builder.buildCor();
        builder.buildRodas();
        System.out.println("Montagem concluida!");
    }
}
