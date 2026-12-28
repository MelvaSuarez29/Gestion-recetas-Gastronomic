package ec.edu.epn.recetas.modelos;

public class Receta {
    private final int id;
    private final String nombre;
    private final String ingrediente;
    private final int porciones;
    private final String dificultad;

    public Receta(int id, String nombre, String ingrediente, int porciones, String dificultad) {
        this.id = id;
        this.nombre = nombre;
        this.ingrediente = ingrediente;
        this.porciones = porciones;
        this.dificultad = dificultad;
    }

    public int getId() {return id;}
    public String getNombre() {return nombre;}
    public String getIngrediente() {return ingrediente;}
    public int getPorciones() {return porciones;}
    public String getDificultad() {return dificultad;}

}
