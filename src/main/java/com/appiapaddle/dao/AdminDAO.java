/*package com.appiapaddle.dao; // Corretto "ackage" in "package"

import com.appiapaddle.database.DbConnection;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class AdminDAO {

    public void resetTotaleSistema() {
        // Lista delle query da eseguire in sequenza.
        // NOTA: Non mettiamo commenti o punti e virgola dentro le stringhe Java per evitare errori.
        String[] queries = {
                // 1. Pulizia Tabelle (Ordine: prima i figli, poi i padri)
                // Se hai la tabella 'vendite_prodotti', scommenta la riga sotto:
                // "DELETE FROM vendite_prodotti",
                "DELETE FROM prenotazioni",
                "DELETE FROM prodotti",
                "DELETE FROM utenti",
                "DELETE FROM categorie",

                // 2. Reset dei contatori ID (Auto Increment) a 1
                // Se hai 'vendite_prodotti', scommenta la riga sotto:
                // "ALTER TABLE vendite_prodotti AUTO_INCREMENT = 1",
                "ALTER TABLE prenotazioni AUTO_INCREMENT = 1",
                "ALTER TABLE prodotti AUTO_INCREMENT = 1",
                "ALTER TABLE utenti AUTO_INCREMENT = 1",
                "ALTER TABLE categorie AUTO_INCREMENT = 1"
        };

        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            // ⚠️ TRUCCO FONDAMENTALE: Disattiviamo i controlli sulle chiavi esterne
            // Altrimenti il DB si blocca dicendo "Non puoi cancellare Utente X perché ha delle prenotazioni"
            stmt.executeUpdate("SET FOREIGN_KEY_CHECKS = 0");

            // Eseguiamo tutte le cancellazioni
            for (String sql : queries) {
                try {
                    stmt.executeUpdate(sql);
                } catch (SQLException ex) {
                    // Stampiamo l'errore ma continuiamo (utile se una tabella è già vuota o non esiste)
                    System.out.println("⚠️ Nota su query: " + sql + " -> " + ex.getMessage());
                }
            }

            // Riattiviamo i controlli di sicurezza
            stmt.executeUpdate("SET FOREIGN_KEY_CHECKS = 1");

            System.out.println("☢️ SISTEMA RESETTATO CON SUCCESSO (Database pulito) ☢️");

        } catch (SQLException e) {
            System.err.println("❌ Errore critico reset: " + e.getMessage());
        }
    }
}*/
package com.appiapaddle.dao;

import com.appiapaddle.database.DbConnection;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Gestisce le operazioni amministrative critiche.
 * ATTENZIONE: Contiene metodi che distruggono i dati.
 */
public class AdminDAO {

    /**
     * Svuota completamente il database e resetta i contatori ID.
     * Disattiva temporaneamente i controlli di sicurezza (Foreign Keys) per evitare errori di blocco.
     */
    public void resetTotaleSistema() {
        String[] queries = {
                "DELETE FROM prenotazioni", // Prima le partite
                "DELETE FROM prodotti",     // Poi il magazzino
                "DELETE FROM utenti",       // Infine gli utenti (che non hanno più partite collegate)

                // Resettiamo i contatori a 1 (così il prossimo ID sarà 1, non 500)
                "ALTER TABLE prenotazioni AUTO_INCREMENT = 1",
                "ALTER TABLE prodotti AUTO_INCREMENT = 1",
                "ALTER TABLE utenti AUTO_INCREMENT = 1"
        };

        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            // 1. Disattiviamo i controlli di integrità referenziale
            // (Altrimenti MySQL impedisce di cancellare un utente se ha delle partite)
            stmt.executeUpdate("SET FOREIGN_KEY_CHECKS = 0");

            // 2. Eseguiamo tutte le cancellazioni
            for (String sql : queries) {
                try {
                    stmt.executeUpdate(sql);
                } catch (SQLException ex) {
                    System.out.println("⚠️ Nota: Tabella forse già vuota. Dettaglio: " + ex.getMessage());
                }
            }

            // 3. Riattiviamo i controlli di sicurezza (IMPORTANTISSIMO!)
            stmt.executeUpdate("SET FOREIGN_KEY_CHECKS = 1");

            System.out.println("☢️ SISTEMA RESETTATO CON SUCCESSO ☢️");

        } catch (SQLException e) {
            System.err.println("❌ Errore critico reset: " + e.getMessage());
        }
    }
}