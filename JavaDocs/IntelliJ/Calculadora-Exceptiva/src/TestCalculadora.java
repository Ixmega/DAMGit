import java.util.InputMismatchException;
import java.util.Scanner;

public class TestCalculadora {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora myCalculator = new Calculadora();
        int opc = 5;
        int resultado = 0;
        do{

            try{
                System.out.println();
                System.out.println("Introduce la operacion a realizar. Aceptadas:");
                System.out.println("suma ; resta ; multiplicacion ; division");
                System.out.print("Opcion: ");
                String operacion = sc.nextLine();
                System.out.print("Operando A: ");
                int a = sc.nextInt();
                System.out.print("Operando B: ");
                int b = sc.nextInt();
                resultado = myCalculator.calcular(a, b, operacion);
                System.out.println(resultado);
            } catch (OperacionNoValidaException e){
                System.out.println("Operacion no aceptada.");
                System.out.println("Error: " + e.getMessage());
            } catch (ArithmeticException e){
                System.out.println("Dividir entre 0?");
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e){
                System.out.println("Debes introducir un numero entero.");
                System.out.println("Error: " + e);
                sc.nextLine();
            }

            System.out.println("¿Quieres realizar otra operacion?");
            System.out.print("Introduce cualquier numero distinto a 0 para repetir: ");
            try{
                opc = sc.nextInt();
            } catch (InputMismatchException e){
                System.out.println("Entrada no valida. Asumiendo si");
                opc = 5;
            }
            sc.nextLine();
        } while(opc != 0);

        sc.close();
    }
}
