public class Rueda{
    private int diametro;

    public Rueda(int diametro) {
        setDiametro(diametro);
    }

    public int getDiametro() {
        return diametro;
    }

    public void setDiametro(int diametro) {
        if (diametro <= 0) {
            throw new IllegalArgumentException("El diametro debe ser menor que 0");
        }
        this.diametro = diametro;
    }

    @Override
    public String toString() {
        return "Rueda{" +
                "diametro=" + diametro +
                '}';
    }
}