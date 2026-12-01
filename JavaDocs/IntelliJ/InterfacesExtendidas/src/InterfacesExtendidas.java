public class InterfacesExtendidas {
    static void main(String[] args) {
        Cancion miTema = new Cancion();

        Reproducible temaReproducible = miTema;
        Grabable temaGrabable = miTema;
        Multimedia temaMultimedia = miTema;

        temaGrabable.grabar();
        temaReproducible.reproducir();
        temaMultimedia.grabar();
        temaMultimedia.reproducir();
        //Por ejemplo esto no: temaGrabable.reproducir();

        Telefono miMovil = new Telefono("Android");
        miMovil.conectar();
        WiFi movilWifi = miMovil;
        movilWifi.conectar();
        Bluetooth movilBlue = miMovil;
        movilBlue.conectar();
        //Al sobreescribirlo en telefono da igual que lo hagamos con referencias:
        //Sí, podemos llamar al metodo conectar en ambas ya que está en ambas
        //Pero no, no hará cada default específico, hará lo sobreescrito en la clase
        Multimedia.mostrarDescripcion();
    }
}
