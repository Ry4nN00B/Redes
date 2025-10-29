package me.ry4nn00b.Model;

public class Host {

    //Host Atributos
    private String nome;
    private String enderecoIP;
    private String mascaraSubrede;
    private int memoria;

    public Host(){}

    public Host(String nome, String enderecoIP, String mascaraSubrede, int memoria){
        this.nome = nome;
        this.enderecoIP = enderecoIP;
        this.mascaraSubrede = mascaraSubrede;
        this.memoria = memoria;
    }

    //Getter's e Setter's
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEnderecoIP() {
        return enderecoIP;
    }
    public void setEnderecoIP(String enderecoIP) {
        this.enderecoIP = enderecoIP;
    }

    public String getMascaraSubrede() {
        return mascaraSubrede;
    }
    public void setMascaraSubrede(String mascaraSubrede) {
        this.mascaraSubrede = mascaraSubrede;
    }

    public int getMemoria() {
        return memoria;
    }
    public void setMemoria(int memoria) {
        this.memoria = memoria;
    }
    
    //Métodos
    public void exibirDetalhes(){

        System.out.println("======== Host ========");
        System.out.println("Nome: " + getNome());
        System.out.println("Endereço IP: " + getEnderecoIP());
        System.out.println("Máscara Subrede: " + getMascaraSubrede());
        System.out.println("Memória: " + getMemoria());

    }
    
}
