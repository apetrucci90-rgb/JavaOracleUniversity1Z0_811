package ripassomirato;

public class Orchestra {
    public static void main (String[] args) {

        Strumento s1 = new Chitarra("Fender");
        Strumento s2 = new Batteria("Tama");
        System.out.println("Creati: " + Strumento.quantiCreati());

    }
}

abstract class Strumento {
    protected String nome;
    private static int strumentiCreati = 0;

    public Strumento(String nome) {
        this.nome = nome;
        strumentiCreati++;
    }
    public abstract void suona();
    public abstract String famiglia();

    public String descrizione() {
        return nome + " - famiglia: " + famiglia();
    }
    public void suonaPiuVolte(int volte) {
        for (int i = 0; i < volte; i++) {
            suona();
        }
    }
    public void suonaPiuVolte() {
        suonaPiuVolte(3);
    }
    public static int quantiCreati() {
        return strumentiCreati;
    }
}


class Chitarra extends Strumento {
    public Chitarra(String nome) {
        super(nome);
    }
    @Override
    public void suona() { 
        System.out.println("DRIIIN");
     }

    @Override
    public String famiglia() { return "Strumenti a corda"; }
}

class Batteria extends Strumento {
    public Batteria(String nome) {
        super(nome);
    }
    @Override
    public void suona() { System.out.println("BOOM-TZ"); }

    @Override
    public String famiglia() { return "Percussioni"; }
}













