package me.ry4nn00b.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import me.ry4nn00b.Model.Host;

public class HostDAO {

    private static final Connection con = SQLConnect.con;

    public void salvarHost(Host host) {
        String query = "INSERT INTO dispositivos (tipo, nome, enderecoIP, mascaraSubrede, memoria) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, "Host");
            stmt.setString(2, host.getNome());
            stmt.setString(3, host.getEnderecoIP());
            stmt.setString(4, host.getMascaraSubrede());
            stmt.setInt(5, host.getMemoria());

            stmt.executeUpdate();
            System.out.println("\nHost salvo com sucesso!\n");

        } catch (SQLException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public List<Host> listarHosts() {
        List<Host> lista = new ArrayList<>();
        String query = "SELECT * FROM dispositivos WHERE tipo = 'Host'";

        try (PreparedStatement stmt = con.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Host h = new Host(
                    rs.getString("nome"),
                    rs.getString("enderecoIP"),
                    rs.getString("mascaraSubrede"),
                    rs.getInt("memoria")
                );
                lista.add(h);
            }

            if (lista.isEmpty()) {
                System.out.println("Nenhum Host encontrado no banco de dados.\n");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar Hosts: " + e.getMessage());
        }

        return lista;
    }
    
}
