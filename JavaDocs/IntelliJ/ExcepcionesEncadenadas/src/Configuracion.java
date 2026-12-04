public class Configuracion {
    public static int leerPuerto(String texto) throws ConfiguracionException {
        int puerto = 0;
        try {
            puerto = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new ConfiguracionException("Puerto no valido: " + texto, e);
        }

        if(puerto < 1 || puerto > 65535) throw new ConfiguracionException("Fuera de rango");

        return puerto;
    }
}
