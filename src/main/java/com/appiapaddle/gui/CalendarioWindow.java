package com.appiapaddle.gui;

import com.appiapaddle.dao.PrenotazioneDAO;
import com.appiapaddle.model.Prenotazione;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class CalendarioWindow extends JFrame {

    private final PrenotazioneDAO dao = new PrenotazioneDAO();
    private final DefaultTableModel modelloTabella;

    public CalendarioWindow() {
        setTitle("Calendario Partite");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Tabella
        String[] cols = {"ID", "Data", "Ora", "Campo", "ID Utente", "Costo"};
        modelloTabella = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        add(new JScrollPane(new JTable(modelloTabella)), BorderLayout.CENTER);

        // Bottoni
        JPanel pBottoni = new JPanel();
        JButton btnNuova = new JButton("➕ Nuova Partita");
        JButton btnAggiorna = new JButton("🔄 Aggiorna");
        JButton btnElimina = new JButton("🗑️ Elimina");
        JButton btnChiudi = new JButton("⬅️ Chiudi");

        pBottoni.add(btnChiudi);
        pBottoni.add(btnAggiorna);
        pBottoni.add(btnNuova);
        pBottoni.add(btnElimina);
        add(pBottoni, BorderLayout.SOUTH);

        // Azioni
        btnChiudi.addActionListener(e -> dispose());
        btnAggiorna.addActionListener(e -> caricaDati());

        btnElimina.addActionListener(e -> {
            int riga = ((JTable)((JScrollPane)getComponent(0)).getViewport().getView()).getSelectedRow();
            if (riga != -1) {
                if(JOptionPane.showConfirmDialog(this, "Eliminare partita?", "Conferma", JOptionPane.YES_NO_OPTION) == 0) {
                    dao.eliminaPrenotazione((int) modelloTabella.getValueAt(riga, 0));
                    caricaDati();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleziona una partita!");
            }
        });

        btnNuova.addActionListener(e -> {
            JTextField tData = new JTextField(LocalDate.now().toString());
            JTextField tOra = new JTextField("18:00");
            JTextField tCampo = new JTextField("1");
            JTextField tUtente = new JTextField(); // Qui l'utente deve mettere l'ID (es. 1)
            JTextField tCosto = new JTextField("40.00");

            Object[] msg = {"Data (AAAA-MM-GG):", tData, "Ora:", tOra, "ID Campo:", tCampo, "ID Giocatore:", tUtente, "Costo (€):", tCosto};

            if (JOptionPane.showConfirmDialog(this, msg, "Prenota Campo", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                try {
                    Prenotazione p = new Prenotazione(
                            LocalDate.parse(tData.getText()),
                            tOra.getText(),
                            Integer.parseInt(tCampo.getText()),
                            Integer.parseInt(tUtente.getText()),
                            Double.parseDouble(tCosto.getText().replace(',', '.'))
                    );
                    if (dao.inserisciPrenotazione(p)) {
                        caricaDati();
                    } else {
                        JOptionPane.showMessageDialog(this, "Errore: Controlla che ID Giocatore esista!");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Dati inseriti non validi.");
                }
            }
        });

        caricaDati();
        setVisible(true);
    }

    private void caricaDati() {
        modelloTabella.setRowCount(0);
        List<Prenotazione> lista = dao.getTuttePrenotazioni();
        for (Prenotazione p : lista) {
            modelloTabella.addRow(new Object[]{
                    p.getId(), p.getDataPartita(), p.getOraInizio(), "Campo " + p.getIdCampo(), p.getIdUtente(), p.getCosto()
            });
        }
    }
}