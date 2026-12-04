public class MainConfiguracion {
    static void main(String[] args) {
        String[] pruebas = {"8080", "abc", "70000"};

        for(String pTexto : pruebas){
            try{
                int puerto = Configuracion.leerPuerto(pTexto);
                System.out.println("Puerto Correcto: " + puerto);
            } catch (ConfiguracionException e){
                System.out.println("Error: " + e.getMessage());
                if(e.getCause() != null){
                    /*e.getCause() → obtiene la excepción original (NumberFormatException).
                        getClass() → obtiene la clase a la que pertenece ese objeto.
                        getSimpleName() → obtiene solamente el nombre de esa clase.*/
                    System.out.println("Causa: " + e.getCause());
                    System.out.println("Tipo: " + e.getCause().getClass().getSimpleName());
                } else {
                    System.out.println("Causa no existente");
                }
            }
            System.out.println("--------------------");
        }
    }
}
