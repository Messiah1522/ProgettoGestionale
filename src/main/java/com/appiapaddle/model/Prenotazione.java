/*package com.appiapaddle.model;

import com.appiapaddle.database.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

public class Prenotazione {
    private int idPrenotazione;
    private int idUtente; // Chi prenota
    private int idCampo;  // Dove gioca
    private LocalDate dataPrenotazione;
    private LocalTime oraInizio;
    private LocalTime oraFine;
    private String tipoPartita; // 'standard' o 'torneo'
    private double prezzo;
    private boolean pagato;

    // Costruttore vuoto
    public Prenotazione() {}

    // Costruttore per creare una NUOVA prenotazione (l'ID lo mette il DB)
    public Prenotazione(int idUtente, int idCampo, LocalDate dataPrenotazione, LocalTime oraInizio, String tipoPartita) {
        this.idUtente = idUtente;
        this.idCampo = idCampo;
        this.dataPrenotazione = dataPrenotazione;
        this.oraInizio = oraInizio;
        this.oraFine = oraInizio.plusMinutes(90); // Calcolo automatico: +90 minuti
        this.tipoPartita = tipoPartita;
        this.prezzo = 10.00; // Prezzo base, modificabile
        this.pagato = false;
    }

    // --- GETTER & SETTER ---
    public int getIdPrenotazione() { return idPrenotazione; }
    public void setIdPrenotazione(int idPrenotazione) { this.idPrenotazione = idPrenotazione; }

    public int getIdUtente() { return idUtente; }
    public void setIdUtente(int idUtente) { this.idUtente = idUtente; }

    public int getIdCampo() { return idCampo; }
    public void setIdCampo(int idCampo) { this.idCampo = idCampo; }

    public LocalDate getDataPrenotazione() { return dataPrenotazione; }
    public void setDataPrenotazione(LocalDate dataPrenotazione) { this.dataPrenotazione = dataPrenotazione; }

    public LocalTime getOraInizio() { return oraInizio; }
    public void setOraInizio(LocalTime oraInizio) {
        this.oraInizio = oraInizio;
        this.oraFine = oraInizio.plusMinutes(90); // Aggiorna la fine se cambi l'inizio
    }

    public LocalTime getOraFine() { return oraFine; }
    // Non mettiamo setOraFine perché si calcola in automatico

    public String getTipoPartita() { return tipoPartita; }
    public void setTipoPartita(String tipoPartita) { this.tipoPartita = tipoPartita; }

    public double getPrezzo() { return prezzo; }
    public void setPrezzo(double prezzo) { this.prezzo = prezzo; }

    public boolean isPagato() { return pagato; }
    public void setPagato(boolean pagato) { this.pagato = pagato; }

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
}*/

package com.appiapaddle.model;

import java.time.LocalDate;

/**
 * Rappresenta una partita prenotata.
 * Collega un Campo, un Utente e una Data/Ora.
 */
public class Prenotazione {
    private int id;
    private LocalDate dataPartita;
    private String oraInizio; // Formato HH:mm (es. "18:00")
    private int idCampo;      // Chiave esterna verso i campi
    private int idUtente;     // Chiave esterna verso gli utenti (chi ha prenotato)
    private double costo;

    public Prenotazione() {}

    public Prenotazione(LocalDate dataPartita, String oraInizio, int idCampo, int idUtente, double costo) {
        this.dataPartita = dataPartita;
        this.oraInizio = oraInizio;
        this.idCampo = idCampo;
        this.idUtente = idUtente;
        this.costo = costo;
    }

    // --- GETTER & SETTER ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDate getDataPartita() { return dataPartita; }
    public void setDataPartita(LocalDate dataPartita) { this.dataPartita = dataPartita; }

    public String getOraInizio() { return oraInizio; }
    public void setOraInizio(String oraInizio) { this.oraInizio = oraInizio; }

    public int getIdCampo() { return idCampo; }
    public void setIdCampo(int idCampo) { this.idCampo = idCampo; }

    public int getIdUtente() { return idUtente; }
    public void setIdUtente(int idUtente) { this.idUtente = idUtente; }

    public double getCosto() { return costo; }
    public void setCosto(double costo) { this.costo = costo; }
}