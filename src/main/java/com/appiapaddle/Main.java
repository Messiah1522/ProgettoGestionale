/*package com.appiapaddle;

import com.appiapaddle.dao.*;
import com.appiapaddle.model.*;
import com.appiapaddle.utils.CalcolatoreCF;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final PrenotazioneDAO prenotazioneDAO = new PrenotazioneDAO();
    private static final UtenteDAO utenteDAO = new UtenteDAO();
    private static final ComuneDAO comuneDAO = new ComuneDAO();
    private static final MagazzinoDAO magazzinoDAO = new MagazzinoDAO(); // Nuovo!
    private static final AdminDAO adminDAO = new AdminDAO(); // Nuovo!

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n🎾 --- APPIA PADDLE MANAGER v3.0 (Full) --- 🎾");
            System.out.println("1. 📅 Calendario & Partite");
            System.out.println("2. 👥 Gestione Giocatori");
            System.out.println("3. 📦 Gestione Magazzino/Bar");
            System.out.println("4. 🔧 Amministrazione & Reset");
            System.out.println("0. 🚪 Esci");
            System.out.print("Scegli: ");

            String input = sc.nextLine();

            switch (input) {
                case "1" -> menuCalendario();
                case "2" -> menuUtenti();
                case "3" -> menuMagazzino();
                case "4" -> menuAdmin();
                case "0" -> {
                    System.out.println("Chiusura sistema. A presto!");
                    return;
                }
                default -> System.out.println("⚠️ Opzione non valida.");
            }
        }
    }

    // =======================================================
    // 📅 MENU CALENDARIO (Con Elimina)
    // =======================================================
    private static void menuCalendario() {
        System.out.println("\n--- 📅 MENU CALENDARIO ---");
        System.out.println("1. Visualizza Tutte le Partite");
        System.out.println("2. Nuova Prenotazione");
        System.out.println("3. ELIMINA Prenotazione");
        System.out.println("0. Indietro");
        System.out.print("Scegli: ");

        String input = sc.nextLine();
        switch (input) {
            case "1" -> prenotazioneDAO.visualizzaCalendario(0);
            case "2" -> gestisciNuovaPrenotazione();
            case "3" -> {
                System.out.print("ID Prenotazione da cancellare: ");
                int id = Integer.parseInt(sc.nextLine());
                if(prenotazioneDAO.eliminaPrenotazione(id)) System.out.println("✅ Cancellata.");
                else System.out.println("❌ Errore/Non trovata.");
            }
        }
    }

    // =======================================================
    // 👥 MENU UTENTI (Con Elimina)
    // =======================================================
    private static void menuUtenti() {
        System.out.println("\n--- 👥 MENU UTENTI ---");
        System.out.println("1. Lista Completa");
        System.out.println("2. Cerca Utente");
        System.out.println("3. Registra Nuovo Utente");
        System.out.println("4. ELIMINA Utente");
        System.out.println("0. Indietro");
        System.out.print("Scegli: ");

        String input = sc.nextLine();
        switch (input) {
            case "1" -> utenteDAO.visualizzaTuttiUtenti();
            case "2" -> {
                System.out.print("Cerca: ");
                utenteDAO.cercaUtente(sc.nextLine());
            }
            case "3" -> registraUtente();
            case "4" -> {
                System.out.print("ID Utente da eliminare (Cancella anche le sue partite!): ");
                int id = Integer.parseInt(sc.nextLine());
                if(utenteDAO.eliminaUtente(id)) System.out.println("✅ Utente rimosso.");
                else System.out.println("❌ Errore/Non trovato.");
            }
        }
    }

    // =======================================================
    // 📦 MENU MAGAZZINO (Nuovo!)
    // =======================================================
    private static void menuMagazzino() {
        System.out.println("\n--- 📦 MAGAZZINO & BAR ---");
        System.out.println("1. Visualizza Stock");
        System.out.println("2. Aggiungi Prodotto");
        System.out.println("3. Rimuovi Prodotto");
        System.out.println("0. Indietro");
        System.out.print("Scegli: ");

        String input = sc.nextLine();
        switch (input) {
            case "1" -> magazzinoDAO.visualizzaProdotti();
            case "2" -> {
                System.out.print("Nome Prodotto (es. Coca Cola): ");
                String nome = sc.nextLine();
                System.out.print("Categoria (Bar/Attrezzatura): ");
                String cat = sc.nextLine();
                System.out.print("Prezzo (€): ");
                double prezzo = Double.parseDouble(sc.nextLine().replace(',', '.'));
                System.out.print("Quantità iniziale: ");
                int qta = Integer.parseInt(sc.nextLine());

                Prodotto p = new Prodotto(nome, cat, prezzo, qta);
                if(magazzinoDAO.inserisciProdotto(p)) System.out.println("✅ Prodotto aggiunto!");
                else System.out.println("❌ Errore.");
            }
            case "3" -> {
                System.out.print("ID Prodotto da rimuovere: ");
                int id = Integer.parseInt(sc.nextLine());
                if(magazzinoDAO.eliminaProdotto(id)) System.out.println("🗑️ Prodotto eliminato.");
                else System.out.println("❌ Errore.");
            }
        }
    }

    // =======================================================
    // 🔧 MENU AMMINISTRAZIONE (Reset)
    // =======================================================
    private static void menuAdmin() {
        System.out.println("\n--- 🔧 AMMINISTRAZIONE ---");
        System.out.println("⚠️ ATTENZIONE: Azioni irreversibili!");
        System.out.println("1. RESET TOTALE SISTEMA (Cancella tutto)");
        System.out.println("0. Indietro");
        System.out.print("Scegli: ");

        if (sc.nextLine().equals("1")) {
            System.out.print("Digita 'RESET' per confermare: ");
            if (sc.nextLine().equals("RESET")) {
                adminDAO.resetTotaleSistema();
            } else {
                System.out.println("Operazione annullata.");
            }
        }
    }

    // --- METODI HELPER PRECEDENTI (gestisciNuovaPrenotazione, registraUtente, ecc.) ---
    // (Incolla qui sotto i metodi 'gestisciNuovaPrenotazione', 'registraUtente', 'selezionaDataGuidata',
    // 'selezionaSlotOrario', 'leggiStringaValida', 'leggiTelefonoValido' dal Main precedente.
    // Sono lunghi ma identici a prima, non li riscrivo per non intasare la chat, ma servono!)

    // --- COPIA/INCOLLA QUI I METODI DEL MAIN V2.1 ---
    private static void gestisciNuovaPrenotazione() {
        System.out.println("\n--- NUOVA PRENOTAZIONE ---");
        try {
            System.out.print("ID Giocatore: ");
            int idUtente = Integer.parseInt(sc.nextLine());
            System.out.print("ID Campo (1, 2 o 3): ");
            int idCampo = Integer.parseInt(sc.nextLine());
            System.out.println("\n--- Selezione Data Partita ---");
            LocalDate data = selezionaDataGuidata(LocalDate.now().getYear(), LocalDate.now().getYear() + 1);
            LocalTime oraScelta = selezionaSlotOrario();
            if (oraScelta == null) return;
            Prenotazione p = new Prenotazione(idUtente, idCampo, data, oraScelta, "standard");
            if (prenotazioneDAO.inserisciPrenotazione(p)) {
                System.out.println("✅ Partita prenotata con successo!");
            } else {
                System.out.println("❌ Errore: Campo occupato.");
            }
        } catch (Exception e) { System.out.println("⚠️ Errore input."); }
    }

    private static void registraUtente() {
        // ... (Copia il contenuto del metodo registraUtente dal Main v2.1) ...
        // Per brevità: è identico a prima. Se ti serve te lo riscrivo tutto.
        System.out.println("\n--- REGISTRAZIONE GIOCATORE ---");
        String nome = leggiStringaValida("Nome: ");
        String cognome = leggiStringaValida("Cognome: ");
        String telefono = leggiTelefonoValido();
        System.out.println("\n--- Data di Nascita ---");
        LocalDate dataNascita = selezionaDataGuidata(1940, LocalDate.now().getYear());
        String sesso = "";
        while (!sesso.equals("M") && !sesso.equals("F")) {
            System.out.print("Sesso (M/F): ");
            sesso = sc.nextLine().toUpperCase();
        }
        String codiceCatastale = null;
        String luogoNascita = "";
        while (codiceCatastale == null) {
            System.out.print("Città di Nascita: ");
            luogoNascita = sc.nextLine();
            codiceCatastale = comuneDAO.getCodiceCatastale(luogoNascita);
            if (codiceCatastale == null) System.out.println("❌ Città non trovata.");
        }
        String cf = CalcolatoreCF.calcola(nome, cognome, dataNascita, sesso, codiceCatastale);
        System.out.println("💡 Codice Fiscale: " + cf);
        Utente u = new Utente(nome, cognome, telefono, "1234", cf, dataNascita, luogoNascita);
        if (utenteDAO.inserisciUtente(u)) System.out.println("✅ Registrato!");
        else System.out.println("❌ Errore.");
    }

    // ... INSERISCI QUI selezionaDataGuidata, selezionaSlotOrario, leggiStringaValida, leggiTelefonoValido ...
    // (Usa quelli del Main v2.1 che erano perfetti)

    private static LocalDate selezionaDataGuidata(int minYear, int maxYear) {
        int anno = 0, mese = 0, giorno = 0;
        while (anno < minYear || anno > maxYear) {
            try { System.out.print("Inserisci Anno (" + minYear + "-" + maxYear + "): "); anno = Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) {}
        }
        while (mese < 1 || mese > 12) {
            try { System.out.print("Inserisci Mese (1-12): "); mese = Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) {}
        }
        int maxGiorni = YearMonth.of(anno, mese).lengthOfMonth();
        while (giorno < 1 || giorno > maxGiorni) {
            try { System.out.print("Inserisci Giorno (1-" + maxGiorni + "): "); giorno = Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) {}
        }
        return LocalDate.of(anno, mese, giorno);
    }

    private static LocalTime selezionaSlotOrario() {
        System.out.println("\n--- SELEZIONA ORARIO ---");
        List<LocalTime> slots = new ArrayList<>();
        LocalTime time = LocalTime.of(7, 0);
        int i = 1;
        boolean stop = false;
        while (!stop) {
            slots.add(time);
            System.out.printf("%d. %s - %s%n", i, time, time.plusMinutes(90));
            LocalTime next = time.plusMinutes(90);
            if (next.isBefore(time) || time.isAfter(LocalTime.of(23, 30))) stop = true;
            else time = next;
            i++;
        }
        System.out.print("Scegli slot: ");
        try {
            int s = Integer.parseInt(sc.nextLine());
            if (s > 0 && s <= slots.size()) return slots.get(s - 1);
        } catch (Exception e) {}
        return null;
    }

    private static String leggiStringaValida(String p) {
        String i; do { System.out.print(p); i = sc.nextLine().trim(); } while(i.isEmpty()); return i;
    }
    private static String leggiTelefonoValido() {
        String i; do { System.out.print("Telefono: "); i = sc.nextLine().trim(); } while(!i.matches("\\d{9,15}")); return i;
    }
}*/