import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero=0;
        boolean verify;
        do {
            verify = true;
            try {
                System.out.println("Introduce el numero: ");
                String texto = sc.nextLine();
                numero = Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Error: " + e.getMessage());
                verify = false;
            } finally {
                System.out.println("Fin de lectura");
            }
        } while (!verify);

        System.out.println("Numero: " + numero);

        //Si hay 2 errores y luego el acierto, habrá 3 ejecuciones del finally

        int[] arrayN = new int[numero];
        int pos = 0;
        do{
            verify = true;
            try{
                System.out.println("Introduce la posicion del Array: ");
                String posText = sc.nextLine();
                pos = Integer.parseInt(posText);
                arrayN[pos] = 67;
            } catch (NumberFormatException e){
                System.out.println("No entero bro");
                System.out.println("Error: " + e.getMessage());
                verify = false;
            } catch (ArrayIndexOutOfBoundsException e){
                System.out.println("Mala posi bro");
                System.out.println("Error: " + e.getMessage());
                verify = false;
            } finally {
                System.out.println("Fin de acceso");
            }
        } while (!verify);
        System.out.println("Acceso correcto, posicion " + pos + " sustituida.");

        /*try{
        } catch (Exception e) {
        } catch (NumberFormatException e){
        }
        Exception 'java.lang.NumberFormatException' has already been caught
        Porque cuando captura una excepcion no captura más, si captura la general no captura la específica
         */
    }
}