/*package com.appiapaddle.dao;

import com.appiapaddle.database.DbConnection;
import com.appiapaddle.model.Prenotazione;

import java.sql.*;

public class PrenotazioneDAO {

    // 1. Metodo di controllo (IMPORTANTE: Evita le doppie prenotazioni)
    public boolean isCampoLibero(int idCampo, Date data, Time inizio, Time fine) {
        // Logica SQL: Cerca se esiste già una prenotazione che si sovrappone a quella richiesta
        String sql = "SELECT COUNT(*) FROM prenotazioni WHERE id_campo = ? AND data_prenotazione = ? " +
                "AND ( (ora_inizio < ? AND ora_fine > ?) )";
        // Spiegazione logica: Se una partita inizia prima che la tua finisca
        // E finisce dopo che la tua è iniziata... allora si scontrano!

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idCampo);
            pstmt.setDate(2, data);
            pstmt.setTime(3, fine);   // Nota l'incrocio dei parametri per la logica SQL
            pstmt.setTime(4, inizio);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) == 0; // Se conta 0, è libero (True). Se conta 1+, è occupato (False).
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false; // Nel dubbio, diciamo che non è libero per sicurezza
    }

    // 2. Metodo per inserire la prenotazione
    public boolean inserisciPrenotazione(Prenotazione p) {

        // Convertiamo le date Java in date SQL
        Date dataSql = Date.valueOf(p.getDataPrenotazione());
        Time inizioSql = Time.valueOf(p.getOraInizio());
        Time fineSql = Time.valueOf(p.getOraFine());

        // PRIMA DI TUTTO: Controlliamo se è libero!
        if (!isCampoLibero(p.getIdCampo(), dataSql, inizioSql, fineSql)) {
            System.out.println("⚠️ ATTENZIONE: Il campo è già occupato in questo orario!");
            return false;
        }

        String sql = "INSERT INTO prenotazioni (id_utente, id_campo, data_prenotazione, ora_inizio, ora_fine, tipo_partita, prezzo_applicato) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, p.getIdUtente());
            pstmt.setInt(2, p.getIdCampo());
            pstmt.setDate(3, dataSql);
            pstmt.setTime(4, inizioSql);
            pstmt.setTime(5, fineSql);
            pstmt.setString(6, p.getTipoPartita());
            pstmt.setDouble(7, p.getPrezzo());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("❌ Errore prenotazione: " + e.getMessage());
            return false;
        }
    }

    // 3. Metodo per vedere il calendario completo
    // type: 0=Tutte, 1=Future, 2=Passate
    public void visualizzaCalendario(int type) {
        String sql = "SELECT p.data_prenotazione, p.ora_inizio, p.ora_fine, c.nome_campo, u.nome, u.cognome " +
                "FROM prenotazioni p " +
                "JOIN utenti u ON p.id_utente = u.id_utente " +
                "JOIN campi c ON p.id_campo = c.id_campo ";

        // Aggiungiamo il filtro WHERE in base al tipo richiesto
        if (type == 1) { // FUTURE
            sql += "WHERE p.data_prenotazione >= CURDATE() ";
        } else if (type == 2) { // PASSATE
            sql += "WHERE p.data_prenotazione < CURDATE() ";
        }

        sql += "ORDER BY p.data_prenotazione DESC, p.ora_inizio ASC";

        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- 📅 CALENDARIO PARTITE ---");
            System.out.printf("%-12s | %-12s | %-20s | %-20s%n", "DATA", "ORA", "CAMPO", "GIOCATORE");
            System.out.println("---------------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-12s | %s-%s | %-20s | %s %s%n",
                        rs.getDate("data_prenotazione"),
                        rs.getTime("ora_inizio").toString().substring(0, 5),
                        rs.getTime("ora_fine").toString().substring(0, 5),
                        rs.getString("nome_campo"),
                        rs.getString("nome"),
                        rs.getString("cognome")
                );
            }
        } catch (SQLException e) {
            System.err.println("Errore: " + e.getMessage());
        }
    }

    // --- METODO NUOVO: ELIMINA UNA PRENOTAZIONE ---
    public boolean eliminaPrenotazione(int id) {
        String sql = "DELETE FROM prenotazioni WHERE id_prenotazione = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            // Se executeUpdate ritorna più di 0, significa che ha cancellato qualcosa
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Errore cancellazione: " + e.getMessage());
            return false;
        }
    }

}*/

package com.appiapaddle.dao;

import com.appiapaddle.database.DbConnection;
import com.appiapaddle.model.Prenotazione;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrenotazioneDAO {

    // --- RECUPERA TUTTO ---
    public List<Prenotazione> getTuttePrenotazioni() {
        List<Prenotazione> lista = new ArrayList<>();
        // Ordiniamo per data (dal più recente) e poi per orario
        String sql = "SELECT * FROM prenotazioni ORDER BY data_partita DESC, ora_inizio ASC";

        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Prenotazione p = new Prenotazione();
                p.setId(rs.getInt("id_prenotazione"));
                p.setDataPartita(rs.getDate("data_partita").toLocalDate());
                p.setOraInizio(rs.getString("ora_inizio"));
                p.setIdCampo(rs.getInt("id_campo"));
                p.setIdUtente(rs.getInt("id_utente"));
                p.setCosto(rs.getDouble("costo_partita"));

                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // --- NUOVA PARTITA ---
    public boolean inserisciPrenotazione(Prenotazione p) {
        String sql = "INSERT INTO prenotazioni (data_partita, ora_inizio, id_campo, id_utente, costo_partita) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDate(1, Date.valueOf(p.getDataPartita()));
            pstmt.setString(2, p.getOraInizio());
            pstmt.setInt(3, p.getIdCampo());
            pstmt.setInt(4, p.getIdUtente());
            pstmt.setDouble(5, p.getCosto());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            // Questo errore esce se metti un ID Utente che non esiste!
            System.err.println("Errore prenotazione (Controlla ID Utente): " + e.getMessage());
            return false;
        }
    }

    // --- ELIMINA ---
    public boolean eliminaPrenotazione(int id) {
        String sql = "DELETE FROM prenotazioni WHERE id_prenotazione = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            return false;
        }
    }
}