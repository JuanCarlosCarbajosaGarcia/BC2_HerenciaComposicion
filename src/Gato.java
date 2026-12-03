public class Gato extends Animal {
    //Gato es un Animal por lo que lo extiende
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
