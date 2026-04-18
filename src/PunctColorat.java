//Problema 2

public class PunctColorat extends Punct {
    private int c;

    public PunctColorat(int x, int y, int c) {
        super(x, y);
        this.c = c;
    }
}

// Este nevoie de crearea unui constructor in clasa PunctColorat, deoarece, așa
// cum se precizează în lecție, dacă superclasa are consturctori cu argumente
// (parametri), trebuie introdus în construcotrii subclasei un apel la unul din
// constructorii superclasei. Altfel, se va genera o eroare de compilare.
