public class Coche {
    public static final char[] CARACTERES_VALIDOS_MATRICULA = {
            'B', 'C', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'M', 'N', 'P', 'R', 'S', 'T', 'V', 'W', 'X', 'Y', 'Z'
    };

    private String matricula, marca;

    public Coche(String matricula, String marca) {
        setMatricula(matricula);
        this.marca = marca;
    }

    public Coche(String matricula){
        setMatricula(matricula);
        this.marca = "Not Established";
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        matricula = matricula.toUpperCase();
        if(!comprobarMatricula(matricula)) {
            throw new IllegalArgumentException("Matricula invalida como tu.");
        }
        this.matricula = matricula;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public String toString() {
        return "Coche{" +
                "matricula='" + matricula + '\'' +
                ", marca='" + marca + '\'' +
                '}';
    }

    public static boolean comprobarMatricula(String m){
        if(m.length() != 7) return false;
        for(int i=0; i<4; i++){
            if(!Character.isDigit(m.charAt(i))){
                return false;
            }
        }
        for(int i=4; i<7; i++){
            boolean found = false;
            for(int j=0; j<CARACTERES_VALIDOS_MATRICULA.length; j++){
                if(m.charAt(i) == CARACTERES_VALIDOS_MATRICULA[j]){
                    found = true;
                    break;
                }
            }
            if(!found) return false;
        }
        return true;
    }
}
