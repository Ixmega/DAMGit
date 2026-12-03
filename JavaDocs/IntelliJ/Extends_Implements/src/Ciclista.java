public class Ciclista extends Deportista implements Exportable{
    private double kilometros;

    public Ciclista(String nombre, double kilometros) {
        super(nombre);
        this.kilometros = kilometros;
    }

    public double getKilometros() {
        return kilometros;
    }

    public void setKilometros(double kilometros) {
        this.kilometros = kilometros;
    }

    @Override
    public double calcularPuntuacion() {
        return kilometros / 10.0;
    }

    @Override
    public String exportar() {
        return nombre + ';' + calcularPuntuacion();
    }
}
