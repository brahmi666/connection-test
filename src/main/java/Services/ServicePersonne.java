package Services;

import Entite.Personne;
import Utlis.DataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ServicePersonne implements IService<Personne> {
    private Connection con2 = DataSource.getInstance().getCon();
    private static Statement stmt;

    private void ensureStatement() throws SQLException {
        if (stmt == null || stmt.isClosed()) {
            stmt = con2.createStatement();
        }
    }


    @Override
    public boolean ajouter(Personne personne) throws SQLException {
        String sql = "INSERT INTO personne (nom, prenom, age) VALUES (?,?,?)";
        try (PreparedStatement pst = con2.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pst.setString(1, personne.getNom());
            pst.setString(2, personne.getPrenom());
            pst.setInt(3, personne.getAge());
            int affected = pst.executeUpdate();
            if (affected > 0) {
                try (ResultSet keys = pst.getGeneratedKeys()) {
                    if (keys.next()) {
                        personne.setId(keys.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    @Override
    public boolean supprimer(Personne personne) throws SQLException {
        ensureStatement();
        String sql = "DELETE FROM personne WHERE id = " + personne.getId();
        int affected = stmt.executeUpdate(sql);
        return affected > 0;
    }

    @Override
    public boolean modifier(Personne personne) throws SQLException {
        ensureStatement();
 
        String sql = "UPDATE personne SET nom = '" + '?' + "', prenom = '" + '?' + "', age = " + personne.getAge() + " WHERE id = " + personne.getId();
        int affected = stmt.executeUpdate(sql);
        return affected > 0;
    }

    @Override
    public List<Personne> afficher() throws SQLException {
        List<Personne> list = new ArrayList<>();
        ensureStatement();
        String sql = "SELECT * FROM personne";
        try (ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                int age = rs.getInt("age");
                list.add(new Personne(id, nom, prenom, age));
            }
        }
        return list;
    }

    @Override
    public Personne findById(int id) throws SQLException {
        ensureStatement();
        String sql = "SELECT * FROM personne WHERE id = " + id;
        try (ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return new Personne(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"), rs.getInt("age"));
            }
        }
        return null;
    }
}
