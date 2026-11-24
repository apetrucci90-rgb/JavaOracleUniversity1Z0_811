# Consegna — Esercizio "Orchestra" 🎸
### Ripasso generale del modulo OOP (Oracle Java Foundations 1Z0-811)

**Obiettivo:** costruire da zero un piccolo programma che usa *tutti* i concetti del modulo in un posto solo: classe astratta, ereditarietà, `@Override`, overload, `static`, interfaccia + costante, polimorfismo, `instanceof`, eccezione custom, `try-catch-finally`.

**Setup**
- Un unico file `Orchestra.java`, prima riga `package ripassomirato;`
- **Una sola** classe `public`: `Orchestra` (quella col `main`). Tutte le altre nello stesso file **senza `public`**.
- Compila: `javac ripassomirato\Orchestra.java` — Esegui: `java ripassomirato.Orchestra`
- Regola d'oro: dopo *ogni* task, compila. Se non è verde, non andare avanti.

---

## I 10 task

### ✅ Task 1 — classe astratta *(FATTO)*
`abstract class Strumento`: campo `protected String nome`; costruttore `Strumento(String nome)`; metodi **astratti** `void suona()` e `String famiglia()`; metodo **concreto** `String descrizione()` → ritorna `nome + " — famiglia: " + famiglia()`.
→ In ChipPay: `Carta`.

### ✅ Task 2 — ereditarietà + @Override + super *(FATTO)*
`class Chitarra extends Strumento`: costruttore con `super(nome)`; `@Override suona()` stampa `"DRIIIN"`; `@Override famiglia()` ritorna `"Strumenti a corda"`.
→ In ChipPay: `CartaDebito`.

### ⬜ Task 3 — seconda sottoclasse
`class Batteria extends Strumento`: costruttore con `super(nome)`; `suona()` stampa `"BOOM TZ"`; `famiglia()` ritorna `"Percussioni"`.
**Ragiona:** perché `Strumento s = new Batteria();` è legale, ma `Batteria b = new Strumento();` no? (due motivi: polimorfismo + `abstract`)
→ In ChipPay: `CartaCredito`.

### ⬜ Task 4 — overload
In `Strumento` aggiungi un metodo concreto `void suonaPiuVolte(int volte)` che chiama `suona()` dentro un ciclo, `volte` volte. Poi un **overload** `void suonaPiuVolte()` (senza argomenti) che chiama `suonaPiuVolte(3)`.
**Ragiona:** perché questi due sono *overload* e non *override*? Cosa cambia tra loro — il nome o la firma?

### ⬜ Task 5 — static
In `Strumento` aggiungi `static int strumentiCreati;` da incrementare **dentro il costruttore**; e `static int quantiCreati()` che lo ritorna. Nel `main`, dopo aver creato gli strumenti, stampa quanti ne hai creati.
**Ragiona:** perché `strumentiCreati` è `static` e `nome` no? (uno è dell'oggetto, l'altro della classe)
→ In ChipPay: i contatori/costanti static.

### ⬜ Task 6 — interfaccia + costante
`interface Accordabile { int LA_RIFERIMENTO_HZ = 440; void accorda(); }`.
Fai in modo che `Chitarra implements Accordabile`: `accorda()` stampa `"Accordo " + nome + " a " + LA_RIFERIMENTO_HZ + " Hz"`.
**Ragiona:** che modificatori ha *implicitamente* `LA_RIFERIMENTO_HZ` in un'interfaccia? (suggerimento: 3 parole chiave)
→ In ChipPay: `Contactless` (interfaccia + costante SOGLIA).

### ⬜ Task 7 — polimorfismo
Nel `main`: crea `Strumento[] orchestra` con dentro almeno una `Chitarra` e una `Batteria`. Con un `for-each`, per ogni `s` stampa `s.descrizione()` e chiama `s.suona()`.
**Ragiona:** perché puoi infilare `Chitarra` e `Batteria` nello stesso array di tipo `Strumento[]`? Quale `suona()` parte per ciascuno — decide il tipo a sinistra o l'oggetto reale?

### ⬜ Task 8 — instanceof + cast
Dentro quel ciclo: se `s instanceof Accordabile`, fai il cast `((Accordabile) s).accorda();`.
**Ragiona:** cosa succederebbe a runtime se facessi il cast `(Accordabile) s` su una `Batteria` (che NON è accordabile) senza il controllo `instanceof`?

### ⬜ Task 9 — eccezione custom (checked) + throw/throws
`class StrumentoScordatoException extends Exception` con costruttore `(String messaggio)` che fa `super(messaggio)`.
In `Chitarra` aggiungi `void controlla(boolean scordata) throws StrumentoScordatoException`: se `scordata` è `true`, fa `throw new StrumentoScordatoException(nome + " è scordata")`.
**Ragiona:** perché il metodo **deve** dichiarare `throws`? Cosa cambierebbe se estendesse `RuntimeException` invece di `Exception`?
→ In ChipPay: le tue 2 eccezioni checked.

### ⬜ Task 10 — try-catch-finally
Nel `main`: chiama `chitarra.controlla(true)` dentro un `try`; `catch (StrumentoScordatoException e)` stampa `e.getMessage()`; un blocco `finally` stampa `"Concerto finito"`.
**Ragiona:** il `finally` viene eseguito se scatta l'eccezione? E se NON scatta? (risposta: in entrambi i casi — verificalo cambiando `true`/`false`)
→ In ChipPay: il `main` con le 3 transazioni.

---

## Criteri di completamento
- Compila senza errori; `java ripassomirato.Orchestra` gira.
- L'output mostra: descrizione + suono di ogni strumento, l'accordatura **solo** per gli strumenti `Accordabile`, il numero di strumenti creati, e la gestione dello strumento scordato col messaggio + `"Concerto finito"`.
- Hai una risposta a voce per **ognuna** delle domande "Ragiona" (sono quelle che ti chiederà il quiz da 90%).

## Dopo l'esercizio
Quiz finale a scelta multipla (10 domande) per misurare il **90%**. Se tutti i "Ragiona" ti vengono naturali, sei pronto.
