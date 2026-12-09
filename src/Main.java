public class Main {
    //Gato extiende Animal
    //Biblioteca contiene Libro
    //Gerente extiende Empleado
    //Bicicleta contiene Rueda
    //Estudiante contiene Asignatura

    public static void main(String[] args) {
        Bicicleta bici = new Bicicleta("BMX",10,10);
        Biblioteca biblioteca = new Biblioteca("fernandos",5,"El principito");
        biblioteca.setLibro("Luna de Sangre");
        biblioteca.setLibro("Lucero");
        biblioteca.setLibro("Informatica");
        biblioteca.setLibro("Programacion");

        System.out.println(bici);
        System.out.println(biblioteca);
    }
}
