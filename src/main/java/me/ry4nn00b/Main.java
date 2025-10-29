package me.ry4nn00b;

import me.ry4nn00b.DAO.SQLConnect;
import me.ry4nn00b.View.Menu;

public class Main {
    public static void main(String[] args) {

        //Abrir Conexão
        SQLConnect.abrirConexao();

        System.out.println("\n==== Sistema de Gerenciamento de Dispositivos de Rede ====\n");

        //Menu
        Menu menu = new Menu();
        menu.exibirMenu();

        //Fechar Conexão
        SQLConnect.fecharConexao();

    }
}