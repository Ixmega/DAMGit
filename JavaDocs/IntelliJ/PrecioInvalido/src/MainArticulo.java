public class MainArticulo {
    static void main(String[] args) {
        Articulo monitor = new Articulo("Monitor", 210);
        System.out.println(monitor);
        monitor.actualizarPrecio(180);
        System.out.println(monitor);
        monitor.actualizarPrecio(0);
        System.out.println(monitor);

        //monitor.actualizarPrecio(-200);
        //No da error el compilador, pero lógicamente sí en la ejecución
        try {
            monitor.actualizarPrecio(-200);
        } catch (PrecioInvalidoException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
