package me.ry4nn00b.View;

import java.util.List;
import java.util.Scanner;

import me.ry4nn00b.DAO.HostDAO;
import me.ry4nn00b.DAO.RoteadorDAO;
import me.ry4nn00b.DAO.SwitchDAO;
import me.ry4nn00b.Model.Host;
import me.ry4nn00b.Model.Roteador;
import me.ry4nn00b.Model.Switch;

public class Menu {
    
    private Scanner sc = new Scanner(System.in);

    //Dispositivos
    private HostDAO hostDAO = new HostDAO();
    private RoteadorDAO roteadorDAO = new RoteadorDAO();
    private SwitchDAO switchDAO = new SwitchDAO();

    public void exibirMenu() {
        while (true) {
            System.out.println("========= MENU =========");
            System.out.println("1. Cadastrar Host");
            System.out.println("2. Cadastrar Roteador");
            System.out.println("3. Cadastrar Switch");
            System.out.println("4. Listar todos os dispositivos");
            System.out.println("5. Buscar dispositivo por Nome/IP");
            System.out.println("6. Sair");
            System.out.print("Opção: ");

        
            int op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1 -> cadastrarHost();
                case 2 -> cadastrarRoteador();
                case 3 -> cadastrarSwitch();
                case 4 -> listarDispositivos();
                case 5 -> localizarDispositivo();
                case 6 -> { System.out.println("Saindo..."); return; }
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    private void cadastrarHost() {
        System.out.println("=== CADASTRAR HOST ===");
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("Endereço IP: "); String ip = sc.nextLine();
        System.out.print("Máscara: "); String mascara = sc.nextLine();
        System.out.print("Memória (MB): "); int mem = Integer.parseInt(sc.nextLine());
        hostDAO.salvarHost(new Host(nome, ip, mascara, mem));
    }

    private void cadastrarRoteador() {
        System.out.println("=== CADASTRAR ROTEADOR ===");
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("IP: "); String ip = sc.nextLine();
        System.out.print("Máscara: "); String mascara = sc.nextLine();
        System.out.print("Memória: "); int mem = Integer.parseInt(sc.nextLine());
        System.out.print("Modelo: "); String modelo = sc.nextLine();
        roteadorDAO.salvarRoteador(new Roteador(nome, ip, mascara, mem, modelo));
    }

    private void cadastrarSwitch() {
        System.out.println("=== CADASTRAR SWITCH ===");
        System.out.print("Nome: "); String nome = sc.nextLine();
        System.out.print("IP: "); String ip = sc.nextLine();
        System.out.print("Máscara: "); String mascara = sc.nextLine();
        System.out.print("Memória: "); int mem = Integer.parseInt(sc.nextLine());
        System.out.print("Modelo: "); String modelo = sc.nextLine();
        System.out.print("Portas: "); int portas = Integer.parseInt(sc.nextLine());
        System.out.print("Banda (Mbps): "); double banda = Double.parseDouble(sc.nextLine());
        switchDAO.salvarSwitch(new Switch(nome, ip, mascara, mem, modelo, portas, banda));
    }

    private void listarDispositivos(){

        //Listar Hosts
        System.out.println("==== LISTA DE HOST ====");
        List<Host> hosts = hostDAO.listarHosts();
        for (Host host : hosts) host.exibirDetalhes();

        //Listar Roteadores
        System.out.println("==== LISTA DE ROTEADOR ====");
        List<Roteador> roteadores = roteadorDAO.listarRoteadores();
        for (Roteador roteador : roteadores) roteador.exibirDetalhes();

        //Listar Switches
        System.out.println("==== LISTA DE SWITCH ====");
        List<Switch> switches = switchDAO.listarSwitch();
        for (Switch switch1 : switches) switch1.exibirDetalhes();

    }

    private void localizarDispositivo(){

        System.out.println("==== LOCALIZAR POR NOME/IP ====");
        System.out.print("Nome/IP: "); String nomeOuIP = sc.nextLine();

        boolean encontrado = false;

        //Buscar nos Hosts
        for (Host host : hostDAO.listarHosts()) {
            if (host.getNome().equalsIgnoreCase(nomeOuIP) || host.getEnderecoIP().equalsIgnoreCase(nomeOuIP)) {
                host.exibirDetalhes();
                encontrado = true;
            }
        }

        //Buscar nos Roteadores
        for (Roteador roteador : roteadorDAO.listarRoteadores()) {
            if (roteador.getNome().equalsIgnoreCase(nomeOuIP) || roteador.getEnderecoIP().equalsIgnoreCase(nomeOuIP)) {
                roteador.exibirDetalhes();
                encontrado = true;
            }
        }

        //Buscar nos Switches
        for (Switch switch1 : switchDAO.listarSwitch()) {
            if (switch1.getNome().equalsIgnoreCase(nomeOuIP) || switch1.getEnderecoIP().equalsIgnoreCase(nomeOuIP)) {
                switch1.exibirDetalhes();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Nenhum dispositivo encontrado com o nome ou IP informado.");
        }

    }

}
