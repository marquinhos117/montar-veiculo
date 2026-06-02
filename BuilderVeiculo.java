package com.montadora;

public interface BuilderVeiculo {
    void buildMotor();
    void buildTransmissao();
    void buildCor();
    void buildRodas();
    Veiculo getVeiculo();
}
