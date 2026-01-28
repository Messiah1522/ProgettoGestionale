/*package com.appiapaddle.dao;

import com.appiapaddle.database.DbConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ComuneDAO {

    public String getCodiceCatastale(String nomeCitta) {
        // LIKE serve per cercare anche se l'utente sbaglia maiuscole/minuscole
        String sql = "SELECT codice_catastale FROM comuni WHERE nome_comune LIKE ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nomeCitta);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getString("codice_catastale");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Ritorna null se la città non esiste nel DB
    }
}*/
package com.appiapaddle.dao;

import com.appiapaddle.database.DbConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ComuneDAO {

    /**
     * Cerca il Codice Catastale di un comune (es. "Roma" -> "H501").
     * Serve per il calcolo del Codice Fiscale.
     */
    public String getCodiceCatastale(String nomeComune) {
        String sql = "SELECT codice_catastale FROM comuni WHERE nome = ?";
        // Usiamo un valore di default per l'estero o errore (Z000 è generico)
        String codice = "Z000";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nomeComune);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    codice = rs.getString("codice_catastale");
                }
            }
        } catch (SQLException e) {
            System.err.println("Errore ricerca comune: " + e.getMessage());
        }
        return codice;
    }
}