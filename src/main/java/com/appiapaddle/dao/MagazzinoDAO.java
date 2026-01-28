/*package com.appiapaddle.dao;

import com.appiapaddle.database.DbConnection;
import com.appiapaddle.model.Prodotto;
import java.sql.*;

public class MagazzinoDAO {

    public boolean inserisciProdotto(Prodotto p) {
        String sql = "INSERT INTO prodotti (nome, categoria, prezzo, quantita) VALUES (?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, p.getNome());
            pstmt.setString(2, p.getCategoria());
            pstmt.setDouble(3, p.getPrezzo());
            pstmt.setInt(4, p.getQuantita());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Errore inserimento: " + e.getMessage());
            return false;
        }
    }

    public void visualizzaProdotti() {
        String sql = "SELECT * FROM prodotti ORDER BY categoria, nome";
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- 📦 MAGAZZINO ---");
            System.out.printf("%-4s | %-20s | %-15s | %-8s | %-5s%n", "ID", "PRODOTTO", "CATEGORIA", "PREZZO", "QTA");
            System.out.println("----------------------------------------------------------------");
            while (rs.next()) {
                System.out.printf("%-4d | %-20s | %-15s | €%-7.2f | %-5d%n",
                        rs.getInt("id_prodotto"), rs.getString("nome"), rs.getString("categoria"),
                        rs.getDouble("prezzo"), rs.getInt("quantita"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean eliminaProdotto(int id) {
        String sql = "DELETE FROM prodotti WHERE id_prodotto = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}*/
package com.appiapaddle.dao;

import com.appiapaddle.database.DbConnection;
import com.appiapaddle.model.Prodotto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MagazzinoDAO {

    // --- LETTURA (READ) ---
    public List<Prodotto> getTuttiProdotti() {
        List<Prodotto> lista = new ArrayList<>();
        // Ordiniamo per categoria così è più bello da vedere
        String sql = "SELECT * FROM prodotti ORDER BY categoria, nome";

        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Prodotto p = new Prodotto(
                        rs.getInt("id_prodotto"),
                        rs.getString("nome"),
                        rs.getString("categoria"),
                        rs.getDouble("prezzo"),
                        rs.getInt("quantita")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // --- SCRITTURA (CREATE) ---
    public boolean inserisciProdotto(Prodotto p) {
        String sql = "INSERT INTO prodotti (nome, categoria, prezzo, quantita) VALUES (?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, p.getNome());
            pstmt.setString(2, p.getCategoria());
            pstmt.setDouble(3, p.getPrezzo());
            pstmt.setInt(4, p.getQuantita());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Errore magazzino: " + e.getMessage());
            return false;
        }
    }

    // --- CANCELLAZIONE (DELETE) ---
    public boolean eliminaProdotto(int id) {
        String sql = "DELETE FROM prodotti WHERE id_prodotto = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            return false;
        }
    }
}