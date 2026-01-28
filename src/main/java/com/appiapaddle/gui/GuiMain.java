package com.appiapaddle.gui;

import com.appiapaddle.dao.AdminDAO;
import javax.swing.*;
import java.awt.*;

/**
 * Schermata Principale (Dashboard).
 * Da qui si accede a tutte le sezioni del programma.
 */
public class GuiMain extends JFrame {

    public GuiMain() {
        // Configurazione Finestra
        setTitle("Appia Paddle Manager vFinal - GUI Edition");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Chiude tutto il programma
        setLocationRelativeTo(null); // Centra nello schermo
        setLayout(new BorderLayout());

        // 1. Intestazione (Header Verde)
        JLabel titolo = new JLabel("🎾 APPIA PADDLE MANAGER", SwingConstants.CENTER);
        titolo.setFont(new Font("Arial", Font.BOLD, 26));
        titolo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        titolo.setOpaque(true);
        titolo.setBackground(new Color(34, 139, 34)); // Forest Green
        titolo.setForeground(Color.WHITE);
        add(titolo, BorderLayout.NORTH);

        // 2. Menu Centrale (Griglia Pulsanti)
        JPanel panelMenu = new JPanel(new GridLayout(3, 2, 20, 20));
        panelMenu.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        // Creazione Bottoni
        JButton btnCalendario = creaBottone("📅 CALENDARIO", "Gestisci Partite");
        JButton btnUtenti = creaBottone("👥 GIOCATORI", "Anagrafica & CF");
        JButton btnMagazzino = creaBottone("📦 MAGAZZINO", "Prodotti & Stock");
        JButton btnAdmin = creaBottone("🔧 RESET DATI", "Attenzione: Cancella tutto");
        JButton btnEsci = creaBottone("🚪 ESCI", "Chiudi programma");

        // Stile speciale per il tasto Admin (Rosso)
        btnAdmin.setBackground(new Color(220, 60, 60));
        btnAdmin.setForeground(Color.RED);

        // --- AZIONI (Event Listeners) ---

        btnCalendario.addActionListener(e -> new CalendarioWindow()); // Apre il Calendario (senza chiudere il menu)
        btnUtenti.addActionListener(e -> new UtentiWindow());         // Apre Utenti
        btnMagazzino.addActionListener(e -> new MagazzinoWindow());   // Apre Magazzino

        // Logica Reset Totale
        btnAdmin.addActionListener(e -> {
            int scelta = JOptionPane.showConfirmDialog(this,
                    "⚠️ SEI SICURO?\nQuesta operazione cancellerà PER SEMPRE:\n- Tutte le partite\n- Tutti i giocatori\n- Tutto il magazzino",
                    "Reset Sistema",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (scelta == JOptionPane.YES_OPTION) {
                new AdminDAO().resetTotaleSistema();
                JOptionPane.showMessageDialog(this, "♻️ Sistema pulito e riavviato!");
            }
        });

        btnEsci.addActionListener(e -> System.exit(0));

        // Aggiunta bottoni al pannello
        panelMenu.add(btnCalendario);
        panelMenu.add(btnUtenti);
        panelMenu.add(btnMagazzino);
        panelMenu.add(btnAdmin);
        panelMenu.add(btnEsci);

        add(panelMenu, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel("System Ready - Database Connected", SwingConstants.CENTER);
        footer.setBorder(BorderFactory.createEmptyBorder(10,0,10,0));
        add(footer, BorderLayout.SOUTH);
    }

    // Helper per creare bottoni con sottotitolo
    private JButton creaBottone(String titolo, String sotto) {
        JButton btn = new JButton("<html><center><b>" + titolo + "</b><br><small>" + sotto + "</small></center></html>");
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        return btn;
    }

    // MAIN: Il punto di partenza di tutto il programma
    public static void main(String[] args) {
        // SwingUtilities.invokeLater garantisce che la grafica sia fluida e non si blocchi all'avvio
        SwingUtilities.invokeLater(() -> {
            new GuiMain().setVisible(true);
        });
    }
}