/*package com.appiapaddle.model;

public class Campo {
    private int idCampo;
    private String nomeCampo;

    public Campo() {}

    public Campo(int idCampo, String nomeCampo) {
        this.idCampo = idCampo;
        this.nomeCampo = nomeCampo;
    }

    public int getIdCampo() { return idCampo; }
    public void setIdCampo(int idCampo) { this.idCampo = idCampo; }

    public String getNomeCampo() { return nomeCampo; }
    public void setNomeCampo(String nomeCampo) { this.nomeCampo = nomeCampo; }
}*/
package com.appiapaddle.model;

/**
 * Rappresenta il campo da gioco (Padel).
 * Mappa la tabella 'campi' (se presente nel DB, o gestito staticamente).
 */
public class Campo {

    private int id;
    private String nome; // Es: "Campo Centrale", "Campo 2 (Indoor)"
    private String tipo; // Es: "Outdoor", "Indoor", "Singolo"

    // --- COSTRUTTORI ---

    public Campo() {}

    public Campo(int id, String nome, String tipo) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
    }

    public Campo(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    // --- GETTER E SETTER ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    // Metodo utile per stampare il nome nella lista a tendina (se la useremo)
    @Override
    public String toString() {
        return nome + " (" + tipo + ")";
    }
}