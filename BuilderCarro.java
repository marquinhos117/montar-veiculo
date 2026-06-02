package com.montadora;

public class BuilderCarro implements BuilderVeiculo {
    private Veiculo veiculo;

    public BuilderCarro() {
        this.veiculo = new Veiculo("Carro");
    }

    @Override public void buildMotor() { veiculo.setMotor("Motor 1.0 Flex"); }
    @Override public void buildTransmissao() { veiculo.setTransmissao("Manual 5 marchas"); }
    @Override public void buildCor() { veiculo.setCor("Prata"); }
    @Override public void buildRodas() { veiculo.setRodas(4); }
    @Override public Veiculo getVeiculo() { return veiculo; }
}
