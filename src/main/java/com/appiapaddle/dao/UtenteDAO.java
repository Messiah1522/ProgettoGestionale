/*package com.appiapaddle.dao;

import com.appiapaddle.database.DbConnection;
import com.appiapaddle.model.Utente;

import java.sql.*; // Importiamo tutto (Connection, Statement, ResultSet, etc.)

public class UtenteDAO {

    // --- METODO NUOVO: INSERISCI UTENTE ---
    public boolean inserisciUtente(Utente u) {
        String sql = "INSERT INTO utenti (nome, cognome, telefono, password, codice_fiscale, data_nascita, luogo_nascita) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, u.getNome());
            pstmt.setString(2, u.getCognome());
            pstmt.setString(3, u.getTelefono());
            pstmt.setString(4, "1234"); // Password default (non la usiamo nella GUI per ora)
            pstmt.setString(5, u.getCodiceFiscale().toUpperCase());
            // Conversione data da LocalDate a SQL Date
            pstmt.setDate(6, java.sql.Date.valueOf(u.getDataNascita()));
            pstmt.setString(7, u.getLuogoNascita());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Errore inserimento utente: " + e.getMessage());
            return false;
        }
    }


  // --- MODIFICA PER LA GRAFICA (Restituisce una LISTA, non stampa) ---
  public java.util.List<Utente> getTuttiUtenti() {
      java.util.List<Utente> lista = new java.util.ArrayList<>();
      String sql = "SELECT * FROM utenti";

      try (Connection conn = DbConnection.getConnection();
           Statement stmt = conn.createStatement();
           ResultSet rs = stmt.executeQuery(sql)) {

          while (rs.next()) {
              Utente u = new Utente(
                      rs.getString("nome"),
                      rs.getString("cognome"),
                      rs.getString("telefono"),
                      rs.getString("password"),
                      rs.getString("codice_fiscale"),
                      rs.getDate("data_nascita").toLocalDate(),
                      rs.getString("luogo_nascita")
              );
              // Dobbiamo settare l'ID manualmente perché il costruttore sopra non ce l'ha
              u.setId(rs.getInt("id_utente"));
              lista.add(u);
          }
      } catch (SQLException e) {
          e.printStackTrace();
      }
      return lista;
  }

    // --- 3. CERCA UTENTE PER NOME (Nuovo!) ---
    // --- 3. CERCA UTENTE (Versione Corretta e Sicura) ---
    public void cercaUtente(String ricerca) {
        // Usiamo i punti di domanda (?) per sicurezza
        String sql = "SELECT * FROM utenti WHERE nome LIKE ? OR cognome LIKE ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Aggiungiamo noi i simboli % qui, così SQL capisce "cerca dentro la parola"
            String pattern = "%" + ricerca + "%";

            pstmt.setString(1, pattern);
            pstmt.setString(2, pattern);

            // Debug: stampiamo cosa stiamo cercando (utile per capire l'errore)
            System.out.println("DEBUG: Cerco nel database: " + pattern);

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("\n--- RISULTATI RICERCA UTENTI ---");
                System.out.printf("%-4s | %-15s | %-15s | %-16s%n", "ID", "NOME", "COGNOME", "CODICE FISCALE");
                System.out.println("----------------------------------------------------------");

                boolean trovato = false;
                while (rs.next()) {
                    trovato = true;
                    System.out.printf("%-4d | %-15s | %-15s | %-16s%n",
                            rs.getInt("id_utente"),
                            rs.getString("nome"),
                            rs.getString("cognome"),
                            rs.getString("codice_fiscale"));
                }

                if (!trovato) {
                    System.out.println("⚠️ Nessun utente trovato con: " + ricerca);
                }
            }
        } catch (SQLException e) {
            System.err.println("Errore ricerca: " + e.getMessage());
        }
    }

    // --- METODO DI SUPPORTO (Serve agli altri due sopra) ---
    private void stampaListaUtenti(String sql) {
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- RISULTATI RICERCA UTENTI ---");
            System.out.printf("%-4s | %-15s | %-15s | %-15s | %-16s%n", "ID", "NOME", "COGNOME", "TELEFONO", "CODICE FISCALE");
            System.out.println("---------------------------------------------------------------------------");

            boolean trovato = false;
            while (rs.next()) {
                trovato = true;
                System.out.printf("%-4d | %-15s | %-15s | %-15s | %-16s%n",
                        rs.getInt("id_utente"),
                        rs.getString("nome"),
                        rs.getString("cognome"),
                        rs.getString("telefono"),
                        rs.getString("codice_fiscale"));
            }

            if (!trovato) {
                System.out.println("⚠️ Nessun utente trovato.");
            }

        } catch (SQLException e) {
            System.err.println("Errore ricerca: " + e.getMessage());
        }
    }

    // --- METODO NUOVO: ELIMINA UTENTE E LE SUE PARTITE ---
    public boolean eliminaUtente(int id) {
        String sqlPren = "DELETE FROM prenotazioni WHERE id_utente = ?";
        String sqlUtente = "DELETE FROM utenti WHERE id_utente = ?";

        try (Connection conn = DbConnection.getConnection()) {
            // 1. Prima elimino le sue prenotazioni (altrimenti il DB si blocca)
            try (PreparedStatement p1 = conn.prepareStatement(sqlPren)) {
                p1.setInt(1, id);
                p1.executeUpdate();
            }

            // 2. Ora posso eliminare l'utente serenamente
            try (PreparedStatement p2 = conn.prepareStatement(sqlUtente)) {
                p2.setInt(1, id);
                return p2.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.err.println("Errore eliminazione utente: " + e.getMessage());
            return false;
        }
    }
}*/
package com.appiapaddle.dao;

import com.appiapaddle.database.DbConnection;
import com.appiapaddle.model.Utente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtenteDAO {

    public List<Utente> getTuttiUtenti() {
        List<Utente> lista = new ArrayList<>();
        String sql = "SELECT * FROM utenti";

        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // Leggiamo 8 campi, incluso il sesso
                Utente u = new Utente(
                        rs.getString("nome"),
                        rs.getString("cognome"),
                        rs.getString("telefono"),
                        rs.getString("password"),
                        rs.getString("codice_fiscale"),
                        rs.getDate("data_nascita").toLocalDate(),
                        rs.getString("luogo_nascita"),
                        rs.getString("sesso") // <--- Importante!
                );
                u.setId(rs.getInt("id_utente"));
                lista.add(u);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean inserisciUtente(Utente u) {
        String sql = "INSERT INTO utenti (nome, cognome, telefono, password, codice_fiscale, data_nascita, luogo_nascita, sesso) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, u.getNome());
            pstmt.setString(2, u.getCognome());
            pstmt.setString(3, u.getTelefono());
            pstmt.setString(4, "1234");
            pstmt.setString(5, u.getCodiceFiscale());
            pstmt.setDate(6, Date.valueOf(u.getDataNascita()));
            pstmt.setString(7, u.getLuogoNascita());
            pstmt.setString(8, u.getSesso()); // <--- Salviamo il sesso

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminaUtente(int id) {
        try (Connection conn = DbConnection.getConnection()) {
            // Elimina prima le prenotazioni
            try (PreparedStatement p1 = conn.prepareStatement("DELETE FROM prenotazioni WHERE id_utente = ?")) {
                p1.setInt(1, id);
                p1.executeUpdate();
            }
            // Poi elimina l'utente
            try (PreparedStatement p2 = conn.prepareStatement("DELETE FROM utenti WHERE id_utente = ?")) {
                p2.setInt(1, id);
                return p2.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            return false;
        }
    }
}