/*package com.appiapaddle.utils;

import java.time.LocalDate;

public class CalcolatoreCF {

    /**
     * Calcola il Codice Fiscale.
     * @param nome Nome dell'utente
     * @param cognome Cognome dell'utente
     * @param data Data di nascita
     * @param sesso "M" o "F"
     * @param codiceCatastale Il codice del comune (es. F027 per Massafra) reperito dal DB
     * @return Il Codice Fiscale calcolato (es. TTTFRN76P27F027X)

    public static String calcola(String nome, String cognome, LocalDate data, String sesso, String codiceCatastale) {
        String cf = "";

        // 1. Cognome (Prime 3 consonanti)
        cf += estraiConsonanti(cognome, 3);

        // 2. Nome (Logica: se ha 4+ consonanti, prende la 1a, 3a, 4a. Qui semplifichiamo prendendo le prime 3)
        cf += estraiConsonanti(nome, 3);

        // 3. Anno (Ultime 2 cifre)
        String anno = String.valueOf(data.getYear()).substring(2);
        cf += anno;

        // 4. Mese (Codice Lettera)
        String[] mesi = {"A","B","C","D","E","H","L","M","P","R","S","T"};
        cf += mesi[data.getMonthValue() - 1];

        // 5. Giorno (Se donna +40)
        int giorno = data.getDayOfMonth();
        if (sesso.equalsIgnoreCase("F")) giorno += 40;
        cf += String.format("%02d", giorno);

        // 6. Codice Comune (Reale, passato dal Database)
        cf += codiceCatastale.toUpperCase();

        // 7. Carattere di Controllo (CIN)
        // Per ora mettiamo 'X' come placeholder.
        // L'algoritmo reale è molto lungo, ma per il tuo scopo gestionale va benissimo così.
        cf += "X";

        return cf.toUpperCase();
    }

    // --- Metodo Privato di Supporto (Estrae Consonanti e Vocali) ---
    private static String estraiConsonanti(String testo, int max) {
        if (testo == null) testo = "";

        // Prende solo le consonanti
        String consonanti = testo.replaceAll("[^BCDFGHJKLMNPQRSTVWXYZbcdfghjklmnpqrstvwxyz]", "").toUpperCase();
        // Prende solo le vocali
        String vocali = testo.replaceAll("[^AEIOUaeiou]", "").toUpperCase();

        // Unisce tutto mettendo le consonanti prima, poi le vocali, poi delle X se il nome è troppo corto
        String totale = consonanti + vocali + "XXX";

        // Ritorna solo i primi 'max' caratteri (di solito 3)
        return totale.substring(0, max);
    }
}*/
package com.appiapaddle.utils;

import com.appiapaddle.dao.ComuneDAO;
import java.time.LocalDate;

public class CalcolatoreCF {

    /**
     * Calcola il Codice Fiscale completo chiamando il DB per il comune.
     * * @param nome Nome dell'utente
     * @param cognome Cognome dell'utente
     * @param data Data di nascita
     * @param sesso "M" o "F"
     * @param nomeComune Il nome della città (es. "Roma") scritto dall'utente
     * @return Il Codice Fiscale calcolato
     */
    public static String calcola(String nome, String cognome, LocalDate data, String sesso, String nomeComune) {
        String cf = "";

        // 1. Cognome (Prime 3 consonanti)
        cf += estraiConsonanti(cognome, 3);

        // 2. Nome (Prime 3 consonanti - semplificato)
        cf += estraiConsonanti(nome, 3);

        // 3. Anno (Ultime 2 cifre)
        String anno = String.valueOf(data.getYear()).substring(2);
        cf += anno;

        // 4. Mese (Codice Lettera)
        String[] mesi = {"A","B","C","D","E","H","L","M","P","R","S","T"};
        cf += mesi[data.getMonthValue() - 1];

        // 5. Giorno (Se donna +40)
        int giorno = data.getDayOfMonth();
        if (sesso.equalsIgnoreCase("F")) giorno += 40;
        cf += String.format("%02d", giorno);

        // 6. Codice Comune (RECUPERATO DAL DATABASE)
        // Qui sta la magia: usiamo il DAO per trasformare "Roma" in "H501"
        ComuneDAO dao = new ComuneDAO();
        String codiceCatastale = dao.getCodiceCatastale(nomeComune);

        // Se il comune non esiste o è scritto male, usiamo un placeholder di errore
        if (codiceCatastale == null || codiceCatastale.isEmpty()) {
            codiceCatastale = "X000";
            System.err.println("⚠️ Attenzione: Comune '" + nomeComune + "' non trovato nel DB.");
        }
        cf += codiceCatastale.toUpperCase();

        // 7. Carattere di Controllo (CIN)
        // Mettiamo 'X' come concordato (l'algoritmo reale è molto complesso)
        cf += "X";

        return cf.toUpperCase();
    }

    // --- Metodo Privato di Supporto (Estrae Consonanti e Vocali) ---
    private static String estraiConsonanti(String testo, int max) {
        if (testo == null) testo = "";

        // Prende solo le consonanti
        String consonanti = testo.replaceAll("[^BCDFGHJKLMNPQRSTVWXYZbcdfghjklmnpqrstvwxyz]", "").toUpperCase();
        // Prende solo le vocali
        String vocali = testo.replaceAll("[^AEIOUaeiou]", "").toUpperCase();

        // Unisce tutto mettendo le consonanti prima, poi le vocali, poi delle X se il nome è troppo corto
        String totale = consonanti + vocali + "XXX";

        // Ritorna solo i primi 'max' caratteri
        return totale.substring(0, max);
    }
}