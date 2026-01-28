/*package com.appiapaddle.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    // ⚠️ Assicurati che il nome del database qui sotto ('appiapaddle') sia lo stesso che hai creato su phpMyAdmin
    private static final String URL = "jdbc:mysql://localhost:3306/appiapaddle";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Questo metodo ci restituisce la connessione pronta all'uso
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}*/
package com.appiapaddle.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsabile della connessione al database MySQL.
 * Utilizza il pattern 'Singleton' per evitare di aprire troppe connessioni simultanee.
 */
public class DbConnection {

    // Configurazione del Database (Modifica qui se cambi nome o password)
    private static final String URL = "jdbc:mysql://localhost:3306/appiapaddle";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Metti la tua password se ne hai una (es. "root")

    // Variabile statica che mantiene l'unica istanza della connessione
    private static Connection connection = null;

    /**
     * Metodo statico per ottenere la connessione.
     * Se la connessione non esiste o è chiusa, ne crea una nuova.
     * Altrimenti restituisce quella già aperta.
     *
     * @return Connection L'oggetto connessione attivo
     * @throws SQLException Se il database non è raggiungibile
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Carichiamo il driver MySQL (obbligatorio per versioni vecchie di Java, buona prassi sempre)
                Class.forName("com.mysql.cj.jdbc.Driver");

                // Creiamo la connessione vera e propria
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                // System.out.println("✅ Connessione al DB riuscita!"); // (Opzionale: scommenta per debug)

            } catch (ClassNotFoundException e) {
                System.err.println("❌ Errore: Driver MySQL non trovato! Hai aggiunto la libreria?");
                e.printStackTrace();
            }
        }
        return connection;
    }
}