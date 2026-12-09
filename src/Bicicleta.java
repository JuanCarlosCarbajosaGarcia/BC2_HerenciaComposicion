public class Bicicleta {
    private String marca;
    Rueda delantera;
    Rueda trasera;

    public Bicicleta(String marca, int delantera, int trasera) {
        this.marca = marca;
        this.delantera = new Rueda(delantera);
        this.trasera = new Rueda(trasera);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public String toString() {
        return "Bicicleta{" +
                "marca='" + marca + '\'' +
                ", delantera=" + delantera +
                ", trasera=" + trasera +
                '}';
    }
}
