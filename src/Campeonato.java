import java.util.ArrayList;

public class Campeonato {

    public static void main(String [] args){


        ArrayList<CocheDeCarreras> lista= new ArrayList<>();

        lista.add(new PrototipoLM("toyota", "la mas reciente", 200, true));

        lista.add(new PrototipoLM("tesla ", "no me se ningun modelo ", 250, true));


        lista.add(new GranTurismo("suzuki", "no me se un modelo de esta marca", 220, 100));
        lista.add(new GranTurismo("audi", "nose", 280, 150));

        for (CocheDeCarreras hola : lista) {
            System.out.println(hola);

            hola.mostrarDato();
            hola.competir();

            System.out.println("=================");


        }





    }



}