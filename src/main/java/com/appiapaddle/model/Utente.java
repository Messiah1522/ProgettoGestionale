/*package com.appiapaddle.model;

import com.appiapaddle.database.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class Utente {
    private int idUtente;
    private String nome;
    private String cognome;
    private String telefono;
    private String password;
    private String codiceFiscale;
    private LocalDate dataNascita;
    private String luogoNascita;

    // Costruttore vuoto
    public Utente() {}

    // Costruttore per creare un NUOVO utente (senza ID, perché lo mette il database)
    public Utente(String nome, String cognome, String telefono, String password,
                  String codiceFiscale, LocalDate dataNascita, String luogoNascita) {
        this.nome = nome;
        this.cognome = cognome;
        this.telefono = telefono;
        this.password = password;
        this.codiceFiscale = codiceFiscale;
        this.dataNascita = dataNascita;
        this.luogoNascita = luogoNascita;
    }

    // --- GETTER (Per leggere i dati) ---
    public int getIdUtente() { return idUtente; }
    public String getNome() { return nome; }
    public String getCognome() { return cognome; }
    public String getTelefono() { return telefono; }
    public String getPassword() { return password; }
    public String getCodiceFiscale() { return codiceFiscale; }
    public LocalDate getDataNascita() { return dataNascita; }
    public String getLuogoNascita() { return luogoNascita; }

    // --- SETTER (Per scrivere i dati) ---
    public void setIdUtente(int idUtente) { this.idUtente = idUtente; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCognome(String cognome) { this.cognome = cognome; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setPassword(String password) { this.password = password; }
    public void setCodiceFiscale(String codiceFiscale) { this.codiceFiscale = codiceFiscale; }
    public void setDataNascita(LocalDate dataNascita) { this.dataNascita = dataNascita; }
    public void setLuogoNascita(String luogoNascita) { this.luogoNascita = luogoNascita; }

    public boolean eliminaUtente(int id) {
        // Attenzione: Prima di eliminare l'utente, bisognerebbe eliminare le sue prenotazioni
        // O il database darà errore (Constraint Violation).
        // Per semplicità qui eliminiamo prima le prenotazioni collegate.
        String sqlPren = "DELETE FROM prenotazioni WHERE id_utente = ?";
        String sqlUtente = "DELETE FROM utenti WHERE id_utente = ?";

        try (Connection conn = DbConnection.getConnection()) {
            // Elimino le prenotazioni
            try (PreparedStatement p1 = conn.prepareStatement(sqlPren)) {
                p1.setInt(1, id);
                p1.executeUpdate();
            }
            // Elimino l'utente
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
package com.appiapaddle.model;

import java.time.LocalDate;

public class Utente {
    private int id;
    private String nome;
    private String cognome;
    private String telefono;
    private String password;
    private String codiceFiscale;
    private LocalDate dataNascita;
    private String luogoNascita;
    private String sesso; // <--- Campo 8

    public Utente() {}

    // Costruttore con TUTTI i campi (8 argomenti)
    public Utente(String nome, String cognome, String telefono, String password,
                  String codiceFiscale, LocalDate dataNascita, String luogoNascita, String sesso) {
        this.nome = nome;
        this.cognome = cognome;
        this.telefono = telefono;
        this.password = password;
        this.codiceFiscale = codiceFiscale;
        this.dataNascita = dataNascita;
        this.luogoNascita = luogoNascita;
        this.sesso = sesso;
    }

    // GETTER & SETTER
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getCodiceFiscale() { return codiceFiscale; }
    public void setCodiceFiscale(String cf) { this.codiceFiscale = cf; }
    public LocalDate getDataNascita() { return dataNascita; }
    public void setDataNascita(LocalDate d) { this.dataNascita = d; }
    public String getLuogoNascita() { return luogoNascita; }
    public void setLuogoNascita(String l) { this.luogoNascita = l; }
    public String getSesso() { return sesso; }
    public void setSesso(String s) { this.sesso = s; }
}