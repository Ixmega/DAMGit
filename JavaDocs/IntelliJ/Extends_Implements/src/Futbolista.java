public class Futbolista extends Deportista implements Exportable, Comparable<Futbolista>{
    private int goles;

    public Futbolista(String nombre, int goles) {
        super(nombre);
        this.goles = goles;
    }

    public int getGoles() {
        return goles;
    }

    public void setGoles(int goles) {
        this.goles = goles;
    }

    @Override
    public double calcularPuntuacion() {
        return goles * 3.0;
    }

    @Override
    public String exportar() {
        return nombre + ';' + calcularPuntuacion();
    }

    @Override
    public int compareTo(Futbolista o) {
        return Integer.compare(o.goles, this.goles);
    }

    @Override
    public String toString() {
        return "Futbolista{" +
                "goles=" + goles +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
