package AgenteFumadoresSinc;

public class Fumador extends Thread{
     private String ingrediente;
    private Agente agente;
    private String nombre;
    private int numeroFumador;
    
    public Fumador(String nombre, String ingrediente, Agente agente, int numeroFumador) {
        this.nombre = nombre;
        this.ingrediente = ingrediente;
        this.agente = agente;
        this.numeroFumador = numeroFumador;
    }
    
    @Override
    public void run() {
        try {
            while (true) {
                // Espera su turno específico
                switch (numeroFumador) {
                    case 1: agente.esperarTurnoFumador1(); break;
                    case 2: agente.esperarTurnoFumador2(); break;
                    case 3: agente.esperarTurnoFumador3(); break;
                }
                
                // Hace y fuma el cigarrillo
                System.out.println(nombre + " toma los ingredientes y hace un cigarrillo");
                Thread.sleep(2000); // Tiempo para hacer y fumar
                System.out.println(nombre + " termina de fumar ✓");
                
                // Notifica al agente que terminó
                agente.terminarDeFumar();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
