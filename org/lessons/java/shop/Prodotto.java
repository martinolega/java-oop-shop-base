import java.util.Random;

public class Prodotto {
    private int codice;
    private String nome;
    private String descrizione;
    private double prezzo;
    private double iva;

    public Prodotto(String nome, String descrizione, double prezzo, double iva) {
        this.nome = nome;
        this.descrizione = descrizione;
        this.prezzo = prezzo;
        this.iva = iva;
        this.codice = (int)(Math.random() * 1000000);
    }

    public Prodotto(String nome, double prezzo, double iva) {
        this.nome = nome;
        this.descrizione = "";
        this.prezzo = prezzo;
        this.iva = iva;
        this.codice = (int)(Math.random() * 1000000);
    }

    public Prodotto(String nome, String descrizione, double prezzo) {
        this.nome = nome;
        this.descrizione = descrizione;
        this.prezzo = prezzo;
        this.iva = prezzo * 1.22;
        this.codice = (int)(Math.random() * 1000000);
    }

    public Prodotto(String nome, double prezzo) {
        this.nome = nome;
        this.descrizione = "";
        this.prezzo = prezzo;
        this.iva = prezzo * 1.22;
        this.codice = (int)(Math.random() * 1000000);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setIva(double iva) {
        this.iva = iva;
    }

    public double getIva() {
        return iva;
    }

    public int getCodice() {
        return codice;
    }

    public String getNomeEsteso() {
        return codice + "-" + nome;
    }
}
