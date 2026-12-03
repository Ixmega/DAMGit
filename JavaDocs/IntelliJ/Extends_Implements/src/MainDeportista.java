import java.util.Arrays;

public class MainDeportista {
    static void main(String[] args) {
        Futbolista[] campeones = {
                new Futbolista("Paco", 6),
                new Futbolista("Raul", 1),
                new Futbolista("Jose Andres", 12),
                new Futbolista("Pepe", 5)
        };

        System.out.println(Arrays.toString(campeones));
        Arrays.sort(campeones);
        System.out.println(Arrays.toString(campeones));
        System.out.println();

        Exportable[] deportistasExportables = {
                new Futbolista("Lucia", 12),
                new Ciclista("Pablo", 250)
        };

        for(Exportable e : deportistasExportables){
            System.out.println(e.exportar());
        }
    }
}
