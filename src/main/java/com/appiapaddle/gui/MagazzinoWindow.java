package com.appiapaddle.gui;

import com.appiapaddle.dao.MagazzinoDAO;
import com.appiapaddle.model.Prodotto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MagazzinoWindow extends JFrame {

    private final MagazzinoDAO dao = new MagazzinoDAO();
    private final DefaultTableModel modelloTabella;

    public MagazzinoWindow() {
        setTitle("Gestione Magazzino & Bar");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Tabella
        String[] cols = {"ID", "Prodotto", "Categoria", "Prezzo (€)", "Q.tà"};
        modelloTabella = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        add(new JScrollPane(new JTable(modelloTabella)), BorderLayout.CENTER);

        // Bottoni
        JPanel pBottoni = new JPanel();
        JButton btnNuovo = new JButton("➕ Nuovo Prodotto");
        JButton btnAggiorna = new JButton("🔄 Aggiorna");
        JButton btnElimina = new JButton("🗑️ Elimina");
        JButton btnChiudi = new JButton("⬅️ Chiudi");

        pBottoni.add(btnChiudi);
        pBottoni.add(btnAggiorna);
        pBottoni.add(btnNuovo);
        pBottoni.add(btnElimina);
        add(pBottoni, BorderLayout.SOUTH);

        // Azioni
        btnChiudi.addActionListener(e -> dispose());
        btnAggiorna.addActionListener(e -> caricaDati());

        btnElimina.addActionListener(e -> {
            int riga = ((JTable)((JScrollPane)getComponent(0)).getViewport().getView()).getSelectedRow();
            if (riga != -1) {
                int id = (int) modelloTabella.getValueAt(riga, 0);
                if (dao.eliminaProdotto(id)) caricaDati();
            } else {
                JOptionPane.showMessageDialog(this, "Seleziona un prodotto!");
            }
        });

        btnNuovo.addActionListener(e -> {
            JTextField tNome = new JTextField();
            JTextField tCat = new JTextField();
            JTextField tPrezzo = new JTextField();
            JTextField tQta = new JTextField();

            Object[] message = {
                    "Nome:", tNome, "Categoria:", tCat, "Prezzo (€):", tPrezzo, "Quantità:", tQta
            };

            if (JOptionPane.showConfirmDialog(this, message, "Nuovo Prodotto", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                try {
                    double p = Double.parseDouble(tPrezzo.getText().replace(',', '.')); // Gestione virgola
                    int q = Integer.parseInt(tQta.getText());
                    Prodotto prod = new Prodotto(tNome.getText(), tCat.getText(), p, q);
                    dao.inserisciProdotto(prod);
                    caricaDati();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Dati non validi (Prezzo o Quantità).");
                }
            }
        });

        caricaDati();
        setVisible(true);
    }

    private void caricaDati() {
        modelloTabella.setRowCount(0);
        List<Prodotto> lista = dao.getTuttiProdotti();
        for (Prodotto p : lista) {
            modelloTabella.addRow(new Object[]{p.getId(), p.getNome(), p.getCategoria(), String.format("%.2f", p.getPrezzo()), p.getQuantita()});
        }
    }
}