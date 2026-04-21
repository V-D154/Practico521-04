public class PrototipoLM extends  CocheDeCarreras {

    private boolean sistemaGibrido;

    public PrototipoLM(String marca, String modelo, int velocidadMaxima, boolean sistemaGibrido) {
        super(marca, modelo, velocidadMaxima);
        this.sistemaGibrido = sistemaGibrido;
    }

    public void competir () {
        if (sistemaGibrido) {
            System.out.println("el prototipo compite  con sistema hibrido");
        } else {
            System.out.println("el prototipo usa motor a combustion");
        }
    }



}