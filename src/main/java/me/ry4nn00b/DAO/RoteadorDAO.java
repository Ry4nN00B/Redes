package me.ry4nn00b.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import me.ry4nn00b.Model.Roteador;

public class RoteadorDAO {

    private static final Connection con = SQLConnect.con;

    public void salvarRoteador(Roteador roteador) {
        String query = "INSERT INTO dispositivos (tipo, nome, enderecoIP, mascaraSubrede, memoria, modelo) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, "Roteador");
            stmt.setString(2, roteador.getNome());
            stmt.setString(3, roteador.getEnderecoIP());
            stmt.setString(4, roteador.getMascaraSubrede());
            stmt.setInt(5, roteador.getMemoria());
            stmt.setString(6, roteador.getModelo());

            stmt.executeUpdate();
            System.out.println("\nRoteador salvo com sucesso!\n");

        } catch (SQLException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public List<Roteador> listarRoteadores() {
        List<Roteador> lista = new ArrayList<>();
        String query = "SELECT * FROM dispositivos WHERE tipo = 'Roteador'";

        try (PreparedStatement stmt = con.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Roteador roteador = new Roteador(
                    rs.getString("nome"),
                    rs.getString("enderecoIP"),
                    rs.getString("mascaraSubrede"),
                    rs.getInt("memoria"),
                    rs.getString("modelo")
                );
                lista.add(roteador);
            }

            if (lista.isEmpty()) {
                System.out.println("Nenhum roteador encontrado no banco de dados.\n");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar os Roteadores: " + e.getMessage());
        }

        return lista;
    }

}
