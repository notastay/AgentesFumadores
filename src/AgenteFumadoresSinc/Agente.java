package AgenteFumadoresSinc;

import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

public class Agente {
    private String[] ingredientes = {"tabaco", "papel", "cerillas"};
    
    
    // Semáforos para cada fumador
    private Semaphore semaforoFumador1 = new Semaphore(0);
    private Semaphore semaforoFumador2 = new Semaphore(0);
    private Semaphore semaforoFumador3 = new Semaphore(0);
    
    // Semáforo para que el agente espere a que terminen de fumar
    private Semaphore semaforoAgente = new Semaphore(1);
    
    private String ingrediente1, ingrediente2;
    
    public void ponerIngredientes() throws InterruptedException {
        semaforoAgente.acquire(); // Espera hasta que pueda poner ingredientes
        
        // Elige dos ingredientes aleatorios diferentes
        int idx1 = ThreadLocalRandom.current().nextInt(3);
        int idx2;
        do {
            idx2 = ThreadLocalRandom.current().nextInt(3);
        } while (idx2 == idx1);
        
        ingrediente1 = ingredientes[idx1];
        ingrediente2 = ingredientes[idx2];
        
        System.out.println("=== Agente pone: " + ingrediente1 + " y " + ingrediente2 + " ===");
        
        // Determina qué fumador debe activarse
        if (ingrediente1.equals("papel") && ingrediente2.equals("cerillas")) {
            semaforoFumador1.release(); // Fumador con tabaco
        } else if (ingrediente1.equals("tabaco") && ingrediente2.equals("cerillas")) {
            semaforoFumador2.release(); // Fumador con papel
        } else if (ingrediente1.equals("tabaco") && ingrediente2.equals("papel")) {
            semaforoFumador3.release(); // Fumador con cerillas
        }
    }
    
    public void terminarDeFumar() {
        System.out.println("--- Fumador termina, agente puede poner nuevos ingredientes ---\n");
        semaforoAgente.release(); // Permite al agente poner nuevos ingredientes
    }
    
    // Métodos para que los fumadores esperen su turno
    public void esperarTurnoFumador1() throws InterruptedException { semaforoFumador1.acquire(); }
    public void esperarTurnoFumador2() throws InterruptedException { semaforoFumador2.acquire(); }
    public void esperarTurnoFumador3() throws InterruptedException { semaforoFumador3.acquire(); }
    
}
