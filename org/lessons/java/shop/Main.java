
public class Main {
    public static void main(String[] args) {
        Prodotto prodotto = new Prodotto("Delitto e castigo", "Capolavoro di Dostoevskij", 20, 22);

        System.out.println("Codice: " + prodotto.getCodice());
        System.out.println("Nome: " + prodotto.getNome());
        System.out.println("Descrizione: " + prodotto.getDescrizione());
        System.out.println("Prezzo: " + prodotto.getPrezzo());
        System.out.println("Iva: " + prodotto.getIva());
        System.out.println("Nome Esteso: " + prodotto.getNomeEsteso());

    }
}
