package me.ry4nn00b.Model;

public class Switch extends Host {

    //Atributos Switch
    private String modelo;
    private int numeroPortas;
    private double larguraBanda;

    public Switch(){}

    public Switch(String nome, String enderecoIP, String mascaraSubrede, int memoria, String modelo, int numeroPortas, double larguraBanda){
        super(nome, enderecoIP, mascaraSubrede, memoria);
        this.modelo = modelo;
        this.numeroPortas = numeroPortas;
        this.larguraBanda = larguraBanda;
    }

    //Getter's e Setter's
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getNumeroPortas() {
        return numeroPortas;
    }
    public void setNumeroPortas(int numeroPortas) {
        this.numeroPortas = numeroPortas;
    }

    public double getLarguraBanda() {
        return larguraBanda;
    }
    public void setLarguraBanda(double larguraBanda) {
        this.larguraBanda = larguraBanda;
    }

    //Métodos
    @Override
    public void exibirDetalhes(){

        System.out.println("======== Switch ========");
        System.out.println("Nome: " + getNome());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Endereço IP: " + getEnderecoIP());
        System.out.println("Máscara Subrede: " + getMascaraSubrede());
        System.out.println("Número de portas: " + getNumeroPortas());
        System.out.println("Memória: " + getMemoria() + "MB");
        System.out.println("Largura de Banda: " + getLarguraBanda() + "Mbps");

    }

}
