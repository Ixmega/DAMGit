public class Corredor implements Comparable<Corredor>{
    private String nombre;
    private double tiempoSegundos;

    @Override
    public int compareTo(Corredor o) {
        //Esto para de menor a mayor tiempo
        //return Double.compare(this.tiempoSegundos, o.tiempoSegundos);
        //Esto para de mayor a menor
        //return Double.compare(o.tiempoSegundos, this.tiempoSegundos);
        //Esto para ordenar alfabeticamente
        return this.nombre.compareTo(o.nombre);
    }

    public Corredor(String nombre, double tiempoSegundos) {
        this.nombre = nombre;
        this.tiempoSegundos = tiempoSegundos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getTiempoSegundos() {
        return tiempoSegundos;
    }

    public void setTiempoSegundos(double tiempoSegundos) {
        this.tiempoSegundos = tiempoSegundos;
    }

    @Override
    public String toString() {
        return "Corredor{" +
                "nombre='" + nombre + '\'' +
                ", tiempoSegundos=" + tiempoSegundos +
                "}\n";
    }
}
