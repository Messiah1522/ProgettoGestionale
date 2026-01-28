/*package com.appiapaddle.model;

public class Prodotto {
    private int id;
    private String nome;
    private String categoria; // Es. "Bar", "Attrezzatura"
    private double prezzo;
    private int quantita;

    public Prodotto() {}

    public Prodotto(String nome, String categoria, double prezzo, int quantita) {
        this.nome = nome;
        this.categoria = categoria;
        this.prezzo = prezzo;
        this.quantita = quantita;
    }

    // Costruttore completo (per quando leggiamo dal DB)
    public Prodotto(int id, String nome, String categoria, double prezzo, int quantita) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.prezzo = prezzo;
        this.quantita = quantita;
    }

    // Getter e Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public double getPrezzo() { return prezzo; }
    public void setPrezzo(double prezzo) { this.prezzo = prezzo; }

    public int getQuantita() { return quantita; }
    public void setQuantita(int quantita) { this.quantita = quantita; }

    @Override
    public String toString() {
        return String.format("[%d] %s (%s) - €%.2f (Qt: %d)", id, nome, categoria, prezzo, quantita);
    }
}*/
package com.appiapaddle.model;

/**
 * Rappresenta un articolo in vendita (Bibite, Racchette, Palline).
 * Mappa la tabella 'prodotti'.
 */
public class Prodotto {
    private int id;
    private String nome;
    private String categoria; // Es: "Bar", "Attrezzatura"
    private double prezzo;
    private int quantita;

    // Costruttore vuoto
    public Prodotto() {}

    // Costruttore per nuovi inserimenti (senza ID)
    public Prodotto(String nome, String categoria, double prezzo, int quantita) {
        this.nome = nome;
        this.categoria = categoria;
        this.prezzo = prezzo;
        this.quantita = quantita;
    }

    // Costruttore completo (con ID, utile per letture dal DB)
    public Prodotto(int id, String nome, String categoria, double prezzo, int quantita) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.prezzo = prezzo;
        this.quantita = quantita;
    }

    // --- GETTER & SETTER ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public double getPrezzo() { return prezzo; }
    public void setPrezzo(double prezzo) { this.prezzo = prezzo; }

    public int getQuantita() { return quantita; }
    public void setQuantita(int quantita) { this.quantita = quantita; }
}