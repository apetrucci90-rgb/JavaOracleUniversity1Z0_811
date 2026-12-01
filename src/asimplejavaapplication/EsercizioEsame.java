package asimplejavaapplication;

public class EsercizioEsame {

    String reparto = "Pasticceria";
    static public void main(String[] args) {
        

        /*
        Chef: Exception in thread "main" 
        java.lang.ArrayIndexOutOfBoundsException: Index 0 
        out of bounds for length 0
        at 
        asimplejavaapplication.EsercizioEsame.main(Esercizio
        Esame.java:7)

        Questo è l'output atteso e significa:
        1) Stampa la prima riga e ritorna Chef: 
        2) Exception in thread "main": è scoppiato un errore
        a runtime (mentre il programma girava, non in compilazione)
        dentro il thread principale main.
        3) java.lang.ArrayIndexOutOfBoundsException: ho chiesto
        una casella di un array che non ha quella casella.
        4) Index 0 out of bounds for length 0: non cèe nemmeno la
        prima casella.
        5) at asimplejavaapplication.EsercizioEsame.main(EsercizioEsane.java:7):
        punto esatto del blocco: package asimple..., classe Ese...,
        riga 7 del file EsercizioEsame.java
        */
        System.out.print("Chef: ");
        System.out.println(args[0]);
        System.err.println("Controllo forno!");

        EsercizioEsame app = new EsercizioEsame();

        System.out.println(app.prepara(args[0]));
    }
        String prepara(String piatto) {
            return reparto + " -> " + piatto;
        }
}
