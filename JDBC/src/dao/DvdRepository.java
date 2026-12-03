package dao;

import Entity.Dvd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DvdRepository {

    public void ajouter(Dvd d) throws SQLException {
        String sql = "INSERT INTO dvd (code, titre, annee, emprunte, realisateur, duree) " +
                "VALUES (?, ?, ?, ?, ?, ?) ON CONFLICT (code) DO NOTHING";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, d.getCode());
            ps.setString(2, d.getTitre());
            ps.setInt(3, d.getAnnee());
            ps.setBoolean(4, !d.estDisponible());
            ps.setString(5, d.getRealisateur());
            ps.setInt(6, d.getDuree());
            ps.executeUpdate();
        }
    }

    public List<Dvd> lister() throws SQLException {
        List<Dvd> dvds = new ArrayList<>();
        String sql = "SELECT * FROM dvd";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Dvd d = new Dvd(
                        rs.getString("code"),
                        rs.getString("titre"),
                        rs.getInt("annee"),
                        rs.getString("realisateur"),
                        rs.getInt("duree"));
                if (rs.getBoolean("emprunte")) {
                    d.emprunter();
                }
                dvds.add(d);
            }
        }
        return dvds;
    }

    public void supprimer(String code) throws SQLException {
        String sql = "DELETE FROM dvd WHERE code = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, code);
            ps.executeUpdate();
        }
    }
}