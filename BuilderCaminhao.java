package com.montadora;

public class BuilderCaminhao implements BuilderVeiculo {
    private Veiculo veiculo;

    public BuilderCaminhao() {
        this.veiculo = new Veiculo("Caminhão");
    }

    @Override public void buildMotor() { veiculo.setMotor("Motor V8 Turbo Diesel"); }
    @Override public void buildTransmissao() { veiculo.setTransmissao("Automatica 12 marchas"); }
    @Override public void buildCor() { veiculo.setCor("Branco"); }
    @Override public void buildRodas() { veiculo.setRodas(6); }
    @Override public Veiculo getVeiculo() { return veiculo; }
}
