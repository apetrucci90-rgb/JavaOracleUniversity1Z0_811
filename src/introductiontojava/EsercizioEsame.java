package introductiontojava;

public class EsercizioEsame {
    public static void main(String[] args) {
        
        String spiegazioneJavac = """
        javac (il compilatore del JDK)
        legge il file sorgente .java, controlla sintassi e tipi e 
        lo traduce in un file .class contenente bytecode. Il
        bytecode non è codice macchina di una CPU reale, ma il
        linguaggio della JVM: per questo lo stesso .class rimane
        identico su ogni piattaforma e javac si ferma qui senza
        eseguire il programma
        """;
        System.out.println(spiegazioneJavac);


        String spiegazioneJava = """
        java avvia la JVM installata su questo sistema operativo.
        La JVM legge il bytecode dal file .class e lo traduce nel 
        codice macchina della CPU locale: il principio WORA, dove
        il bytecode è unico ma la JVM cambia per ogni piattaforma.
        """;
        System.out.println(spiegazioneJava);

        String spiegazioneJdk = """
        La JVM è la macchina virtuale che esegue il bytecode (.class),
        ma da sola non compila file .java. Il JDK è il pacchetto
        completo per chi sviluppa: contiene la JVM, le librerie
        standard e gli strumenti di sviluppo come javac (compilatore)
        e jshell.
        """;
        System.out.println(spiegazioneJdk);

        String spiegazioneModi = """
        - Modo classico: prima compilo con 'javac
        introductiontojava/EsercizioEsame.java' (crea il file
        .class su disco), poi eseguo con 'java
        introductiontojava.EsercizioEsame' (nome package.Classe,
        senza estensione).
        - Source-file mode: 'java
        introductiontojava/EsercizioEsame.java' compila in RAM
        ed esegue subito senza creare .class su disco
        """;
        System.out.println(spiegazioneModi);

        String spiegazionePuntiSopra = """
        Questi quattro punti sono il ciclo completo di un programma
        Java: con cosa lo scrivo, cosa produce quando lo compilo,
        come fa  a girare su qualsiasi PC, come lo lancio.
        """;
        System.out.println(spiegazionePuntiSopra);
    }  
}

class InfoPiattaforma {
    public static void main(String[] args) {
        System.out.println("Sistema operativo: " +
            System.getProperty("os.name"));
        System.out.println("Versione JVM: " +
            System.getProperty("java.version"));
        System.out.println("Processore: " +
            System.getProperty("os.arch"));
        System.out.println("Nome Utente: " +
            System.getProperty("user.name"));
    }
}
/*
Avendo due classi che hanno entrambe public static void main(...)
quando premo Run ho due punti di ingresso e devo scegliere da
dove partire. 
Non posso dichiare anche InfoPiattaforna come public, perché
la sola classe public deve avere lo stesso nome del file.

System.out.println("Sistema operativo: " +
            System.getProperty("os.name"));
        System.out.println("Versione JVM: " +
            System.getProperty("java.version"));
        System.out.println("Processore: " +
            System.getProperty("os.arch"));
        System.out.println("Nome Utente: " +
            System.getProperty("user.name"));

Questi sono 4 metodi della libreria standard java.lang.System
che legge i dati reali dell'ambiente in cui gira la JVM:
Sistema Operativo, versiione della JVM, architettura della
CPU vista dalla JVM, utente del sistema operativo.
*/