package com.appiapaddle.gui;

import com.appiapaddle.dao.UtenteDAO;
import com.appiapaddle.model.Utente;
import com.appiapaddle.utils.CalcolatoreCF;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class UtentiWindow extends JFrame {

    private final UtenteDAO dao = new UtenteDAO();
    private final DefaultTableModel modelloTabella;

    public UtentiWindow() {
        setTitle("Gestione Giocatori");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // 1. COLONNE TABELLA
        String[] colonne = {"ID", "Nome", "Cognome", "Sesso", "Città", "Codice Fiscale"};
        modelloTabella = new DefaultTableModel(colonne, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        // Creiamo la tabella e la salviamo in una variabile locale
        JTable tabella = new JTable(modelloTabella);
        add(new JScrollPane(tabella), BorderLayout.CENTER);

        // 2. BOTTONI
        JPanel panelBottoni = new JPanel();
        JButton btnNuovo = new JButton("➕ Nuovo Giocatore");
        JButton btnElimina = new JButton("🗑️ Elimina");
        JButton btnIndietro = new JButton("⬅️ Chiudi");

        panelBottoni.add(btnIndietro);
        panelBottoni.add(btnNuovo);
        panelBottoni.add(btnElimina);
        add(panelBottoni, BorderLayout.SOUTH);

        // --- AZIONI ---

        btnIndietro.addActionListener(e -> dispose());
        btnNuovo.addActionListener(e -> mostraFormInserimento());

        // CORREZIONE QUI: Usiamo direttamente la variabile 'tabella' invece di getComponent(0)
        btnElimina.addActionListener(e -> {
            int riga = tabella.getSelectedRow(); // Molto più semplice e sicuro!

            if (riga != -1) {
                // Chiediamo conferma
                if (JOptionPane.showConfirmDialog(this, "Eliminare definitivamente l'utente selezionato?", "Conferma Eliminazione", JOptionPane.YES_NO_OPTION) == 0) {
                    // Prendiamo l'ID dalla colonna 0
                    int id = (int) modelloTabella.getValueAt(riga, 0);
                    dao.eliminaUtente(id);
                    caricaDati(); // Ricarichiamo la lista
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleziona un giocatore dalla lista per eliminarlo!");
            }
        });

        caricaDati();
        setVisible(true);
    }

    // FORM DI INSERIMENTO
    private void mostraFormInserimento() {
        JTextField txtNome = new JTextField();
        JTextField txtCognome = new JTextField();
        JTextField txtTelefono = new JTextField();
        JTextField txtData = new JTextField("YYYY-MM-DD");
        JTextField txtCitta = new JTextField();

        // Sesso
        JRadioButton rbM = new JRadioButton("M", true);
        JRadioButton rbF = new JRadioButton("F");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbM); bg.add(rbF);
        JPanel pSesso = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pSesso.add(rbM); pSesso.add(rbF);

        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        panel.add(new JLabel("Nome:")); panel.add(txtNome);
        panel.add(new JLabel("Cognome:")); panel.add(txtCognome);
        panel.add(new JLabel("Sesso:")); panel.add(pSesso);
        panel.add(new JLabel("Data (aaaa-mm-gg):")); panel.add(txtData);
        panel.add(new JLabel("Città Nascita:")); panel.add(txtCitta);
        panel.add(new JLabel("Telefono:")); panel.add(txtTelefono);

        int result = JOptionPane.showConfirmDialog(null, panel, "Nuovo Giocatore", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String nome = txtNome.getText();
                String cognome = txtCognome.getText();
                String sesso = rbM.isSelected() ? "M" : "F";
                LocalDate data = LocalDate.parse(txtData.getText());
                String citta = txtCitta.getText();

                // Calcolo CF automatico
                String cf = CalcolatoreCF.calcola(nome, cognome, data, sesso, citta);

                Utente u = new Utente(nome, cognome, txtTelefono.getText(), "1234", cf, data, citta, sesso);

                if (dao.inserisciUtente(u)) {
                    JOptionPane.showMessageDialog(this, "Giocatore inserito con successo!\nCF: " + cf);
                    caricaDati();
                } else {
                    JOptionPane.showMessageDialog(this, "Errore salvataggio. Controlla che la città esista nel DB.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Dati non validi (controlla il formato data AAAA-MM-GG).");
            }
        }
    }

    private void caricaDati() {
        modelloTabella.setRowCount(0);
        List<Utente> lista = dao.getTuttiUtenti();
        for (Utente u : lista) {
            modelloTabella.addRow(new Object[]{
                    u.getId(), u.getNome(), u.getCognome(), u.getSesso(), u.getLuogoNascita(), u.getCodiceFiscale()
            });
        }
    }
}