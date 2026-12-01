public class Telefono implements WiFi, Bluetooth{
    private String marca;

    //Si no lo sobreescribimos da
    //Telefono inherits unrelated defaults for conectar() from types WiFi and Bluetooth
    @Override
    public void conectar() {
        WiFi.super.conectar();
        System.out.println("Sobreescrito en telefono.");
    }

    public Telefono(String marca) {
        this.marca = marca;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
}
