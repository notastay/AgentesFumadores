package AgenteFumadores;

import java.util.concurrent.ThreadLocalRandom;

public class Agente {
    private String[] ingredientes = {"tabaco", "papel", "cerillas"};
    
    public void ponerIngredientes() {
        // Elige dos ingredientes aleatorios diferentes
        int idx1 = ThreadLocalRandom.current().nextInt(3);
        int idx2;
        do {
            idx2 = ThreadLocalRandom.current().nextInt(3);
        } while (idx2 == idx1);
        
        String ingrediente1 = ingredientes[idx1];
        String ingrediente2 = ingredientes[idx2];
        
        System.out.println("Agente pone: " + ingrediente1 + " y " + ingrediente2);
    }
}
