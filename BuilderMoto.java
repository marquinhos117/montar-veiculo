package com.montadora;

public class BuilderMoto implements BuilderVeiculo {
    private Veiculo veiculo;

    public BuilderMoto() {
        this.veiculo = new Veiculo("Moto");
    }

    @Override public void buildMotor() { veiculo.setMotor("Motor 250cc"); }
    @Override public void buildTransmissao() { veiculo.setTransmissao("Manual 6 marchas"); }
    @Override public void buildCor() { veiculo.setCor("Preta"); }
    @Override public void buildRodas() { veiculo.setRodas(2); }
    @Override public Veiculo getVeiculo() { return veiculo; }
}
