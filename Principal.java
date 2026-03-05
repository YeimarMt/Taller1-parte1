import java.util.ArrayList;
import java.util.List;


public class Principal {

    public static void main(String[] args) {

         List<AnalistaDatos> listaAnalistas = new ArrayList<>();

        listaAnalistas.add(new AnalistaBigData());
        listaAnalistas.add(new AnalistaBusinessIntelligence());
        listaAnalistas.add(new AnalistaMachineLearning());

        for (AnalistaDatos analista : listaAnalistas) {
            analista.analizarDatos();
        }
        
    }

    
}
