package AgenteFumadores;

public class ProblemaFumadores {
    public static void main(String[] args) {
        Agente agente = new Agente();
        
        Fumador f1 = new Fumador("Fumador1 (Tabaco)", "tabaco", agente);
        Fumador f2 = new Fumador("Fumador2 (Papel)", "papel", agente);
        Fumador f3 = new Fumador("Fumador3 (Cerillas)", "cerillas", agente);
        
        f1.start();
        f2.start();
        f3.start();
        
        // El agente pone ingredientes continuamente
        while (true) {
            agente.ponerIngredientes();
            try {
                Thread.sleep(500); // Pone ingredientes rápidamente
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
