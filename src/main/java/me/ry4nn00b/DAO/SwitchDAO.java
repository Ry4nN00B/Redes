package me.ry4nn00b.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import me.ry4nn00b.Model.Switch;

public class SwitchDAO {

    private static final Connection con = SQLConnect.con;

    public void salvarSwitch(Switch switch1) {
        String query = "INSERT INTO dispositivos (tipo, nome, enderecoIP, mascaraSubrede, memoria, modelo, banda, portas) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, "Switch");
            stmt.setString(2, switch1.getNome());
            stmt.setString(3, switch1.getEnderecoIP());
            stmt.setString(4, switch1.getMascaraSubrede());
            stmt.setInt(5, switch1.getMemoria());
            stmt.setString(6, switch1.getModelo());
            stmt.setDouble(7, switch1.getLarguraBanda());
            stmt.setInt(8, switch1.getNumeroPortas());

            stmt.executeUpdate();
            System.out.println("\nSwitch salvo com sucesso!\n");

        } catch (SQLException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public List<Switch> listarSwitch() {
        List<Switch> lista = new ArrayList<>();
        String query = "SELECT * FROM dispositivos WHERE tipo = 'Switch'";

        try (PreparedStatement stmt = con.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Switch switch1 = new Switch(
                    rs.getString("nome"),
                    rs.getString("enderecoIP"),
                    rs.getString("mascaraSubrede"),
                    rs.getInt("memoria"),
                    rs.getString("modelo"),
                    rs.getInt("portas"),
                    rs.getDouble("banda")
                );
                lista.add(switch1);
            }

            if (lista.isEmpty()) {
                System.out.println("Nenhum Switch encontrado no banco de dados.\n");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar os Switch: " + e.getMessage());
        }

        return lista;
    }
    
}
