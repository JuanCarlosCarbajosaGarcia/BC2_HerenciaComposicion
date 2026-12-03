public class Gato extends Animal {
    private int patron;

    public Gato(int patas, int patron) {
        super(patas);
        setPatron(patron);
    }

    public int getPatron() {
        return patron;
    }

    public void setPatron(int patron) {
        this.patron = patron;
    }
}
