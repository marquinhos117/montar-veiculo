package com.montadora;

public class Veiculo {
    private String tipo;
    private String motor;
    private String transmissao;
    private String cor;
    private int rodas;

    public Veiculo(String tipo) {
        this.tipo = tipo;
    }

    public void setMotor(String motor) { this.motor = motor; }
    public void setTransmissao(String transmissao) { this.transmissao = transmissao; }
    public void setCor(String cor) { this.cor = cor; }
    public void setRodas(int rodas) { this.rodas = rodas; }

    public void exibirInfo() {
        System.out.println("Veiculo: " + tipo);
        System.out.println(" - Motor: " + motor);
        System.out.println(" - Transmissao: " + transmissao);
        System.out.println(" - Cor: " + cor);
        System.out.println(" - Rodas: " + rodas);
    }
}
