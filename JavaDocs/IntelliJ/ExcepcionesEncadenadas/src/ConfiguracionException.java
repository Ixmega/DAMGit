public class ConfiguracionException extends Exception {
    public ConfiguracionException(String message) {
        super(message);
    }
    public ConfiguracionException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
