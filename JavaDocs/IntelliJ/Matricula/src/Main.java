public class Main {


    static void main(String[] args) {
        Coche miMatricula = new Coche("6754JKH");
        System.out.println(miMatricula);

        try{
            miMatricula.setMatricula("5432DC");
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println(miMatricula);

    }

}
