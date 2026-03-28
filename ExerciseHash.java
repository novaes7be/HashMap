import java.util.HashMap;
import java.util.Map;

public class ExerciseHash {

    public static void main(String[] args) {

        //Map< tipo da chave, tipo do valor > nome do mapa = novo HashMap ( mapa em formato de tabela ); 
        
        Map< Integer, String > mapa = new HashMap<>();

        //adicionando valores ( mapa.put(chave, valor));

            mapa.put(1, "Bernardo");
            mapa.put(2, "Vinicius");
            mapa.put(3, "Guilherme");
            mapa.put(4, "Nicolas");

        // for each para percorrer o mapa pelas chaves e o Set, que é um conjunto sem repeticao de valores. 

        for(Integer keyInteger : mapa.keySet()) {
            System.out.println( "A chave: " + keyInteger + " Retorna " +  "-> "  + mapa.get(keyInteger));
        }

        mapa.isEmpty(); // checa se esta vazio
        mapa.replace(1, "Be"); // substitui o valor na respectiva chave

        System.out.println("\n\nO mapa depois das mudanças é assim: " + mapa);

        mapa.clear(); // apaga os valores do mapa. 

        System.out.println("\nAgora ele esta vazio: " + mapa);
    }
}