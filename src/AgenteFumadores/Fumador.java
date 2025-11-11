package AgenteFumadores;

class Fumador extends Thread {
    private String ingrediente;
    private Agente agente;
    private String nombre;
    
    public Fumador(String nombre, String ingrediente, Agente agente) {
        this.nombre = nombre;
        this.ingrediente = ingrediente;
        this.agente = agente;
    }
    
    private boolean necesitaEstosIngredientes(String ing1, String ing2) {
        // Verifica si estos son los dos ingredientes que le faltan
        return !ing1.equals(ingrediente) && !ing2.equals(ingrediente);
    }
    
    @Override
    public void run() {
        while (true) {
            // PROBLEMA: Todos verifican al mismo tiempo sin coordinación
            if (necesitaEstosIngredientes("tabaco", "papel") || 
                necesitaEstosIngredientes("tabaco", "cerillas") ||
                necesitaEstosIngredientes("papel", "cerillas")) {
                
                System.out.println(nombre + " toma los ingredientes y hace un cigarrillo");
                try {
                    Thread.sleep(1000); // Tiempo para hacer y fumar el cigarrillo
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println(nombre + " termina de fumar");
            }
        }
    }
}
