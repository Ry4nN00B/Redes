package me.ry4nn00b.Model;

import java.util.ArrayList;
import java.util.List;

public class Roteador extends Host {

    //Roteador Atributos
    private String modelo;
    private List<Interface> interfaces;

    //Classe interna para interface
    public class Interface{
        
        //Interface Atributos
        private String ip;
        private String mascara;

        public Interface(String ip, String mascara){
            this.ip = ip;
            this.mascara = mascara;
        }

    }

    public Roteador(){}

    public Roteador(String nome, String enderecoIP, String mascaraSubrede, int memoria, String modelo){
        super(nome, enderecoIP, mascaraSubrede, memoria);
        this.modelo = modelo;
        this.interfaces = new ArrayList<>();
    }

    //Getter's e Setter's
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public List<Interface> getInterfaces() {
        return interfaces;
    }
    
    //Metodos
    public void adicionarInterface(String ip, String mascara) {
        if (interfaces.size() >= 4) {
            System.out.println("Erro: um roteador pode ter no máximo 4 interfaces.");
        } else {
            interfaces.add(new Interface(ip, mascara));
        }
    }

    @Override
    public void exibirDetalhes(){

        System.out.println("======== Roteador ========");
        System.out.println("Nome: " + getNome());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Endereço IP: " + getEnderecoIP());
        System.out.println("Máscara Subrede: " + getMascaraSubrede());
        System.out.println("Memória: " + getMemoria() + "MB");
        System.out.println("Interfaces: ");
        for(Interface i : interfaces){
            System.out.println(" - " + i);
        }

    }

}
