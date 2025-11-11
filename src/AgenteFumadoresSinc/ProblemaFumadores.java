package AgenteFumadoresSinc;

public class ProblemaFumadores {
     public static void main(String[] args) {
        Agente agente = new Agente();
        
        // Crear fumadores
        Fumador f1 = new Fumador(
            "Fumador1 (Tabaco)", "tabaco", agente, 1);
        Fumador f2 = new Fumador(
            "Fumador2 (Papel)", "papel", agente, 2);
        Fumador f3 = new Fumador(
            "Fumador3 (Cerillas)", "cerillas", agente, 3);
        
        f1.start();
        f2.start();
        f3.start();
        
        // El agente pone ingredientes de forma controlada
        try {
            while (true) {
                agente.ponerIngredientes();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
