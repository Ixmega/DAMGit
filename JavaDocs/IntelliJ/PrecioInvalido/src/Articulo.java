public class Articulo {
    private String nombre;
    private double precio;

    public void actualizarPrecio(double nuevoPrecio){
        if(nuevoPrecio < 0) throw new PrecioInvalidoException("No puede haber un precio negativo.");
        this.precio = nuevoPrecio;
    }

    public Articulo(String nombre, double precio) {
        actualizarPrecio(precio);
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "Articulo{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}
