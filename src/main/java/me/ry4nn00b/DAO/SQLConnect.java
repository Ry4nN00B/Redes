package me.ry4nn00b.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SQLConnect {

    public static String prefix = "[Redes] ";
    public static Connection con;

    public static Connection abrirConexao() {
        String url = "jdbc:sqlite:redes.db";
        try {
            con = DriverManager.getConnection(url);
            criarTabela();
            System.out.println(prefix + "Conexão estabelecida com sucesso!");
        } catch (SQLException e) {
            System.out.println(prefix + "Não foi possível estabelecer uma conexão!");
        }
        return con;
    }

    public static void fecharConexao() {
        if (con != null) {
            try {
                con.close();
                System.out.println(prefix + "Conexão encerrada com sucesso.");
            } catch (SQLException e) {
                System.out.println(prefix + "Erro ao encerrar a conexão!");
            }
        }
    }

    private static void criarTabela() {
        String query = """
        CREATE TABLE IF NOT EXISTS dispositivos (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            tipo TEXT NOT NULL,
            nome TEXT NOT NULL,
            enderecoIP TEXT NOT NULL,
            mascaraSubrede TEXT,
            memoria INTEGER,
            modelo TEXT,
            portas INTEGER,
            banda REAL
        );
        """;

        try (PreparedStatement stm = con.prepareStatement(query)) {
            stm.executeUpdate();
            System.out.println(prefix + "A tabela foi carregada com sucesso!");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println(prefix + "Não foi possível gerar a tabela, verifique o código!");
        }
    }

}
