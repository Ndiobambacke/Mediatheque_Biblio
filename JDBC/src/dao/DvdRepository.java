package dao;

import Entity.Document;
import Entity.Dvd;
import Interface.DocumentDao;
import Interface.Empruntable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DvdRepository implements DocumentDao <Dvd>{

    @Override
    public Document save(Dvd d) {
        String sql = "INSERT INTO dvd (code, titre, annee, emprunte, realisateur, duree) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, d.getCode());
            ps.setString(2, d.getTitre());
            ps.setInt(3, d.getAnnee());
            ps.setBoolean(4, !d.estDisponible());
            ps.setString(5, d.getRealisateur());
            ps.setInt(6, d.getDuree());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
    @Override
    public Optional<Dvd> findById(String code) {
        return Optional.empty();
    }
    @Override
    public List<Dvd> findAll() {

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
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return dvds;
    }

    @Override
    public boolean delete(String code) {
        String sql = "DELETE FROM dvd WHERE code = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, code);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}