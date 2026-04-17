import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainThreadSafeArrayList {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(10);
        ThreadSafeArrayList<Integer> lista = new ThreadSafeArrayList<>();
        
        // Adiciona valores iniciais
        System.out.println("=== ADICIONANDO VALORES ===");
        for (int i = 0; i < 5; i++) {
            final int valor = i;
            executor.submit(() -> lista.addValor(valor));
        }
        
        try {
            Thread.sleep(1000);  // Aguarda adições
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Testa leitura paralela
        System.out.println("\n=== LENDO VALORES ===");
        for (int i = 0; i < 5; i++) {
            final int index = i;
            executor.submit(() -> {
                Integer valor = lista.getValor(index);
                System.out.println(Thread.currentThread().getName() + " read: " + valor);
            });
        }
        
        try {
            Thread.sleep(1000);  // Aguarda leituras
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Testa tamanho
        System.out.println("\n=== VERIFICANDO TAMANHO ===");
        for (int i = 0; i < 3; i++) {
            executor.submit(() -> {
                int tamanho = lista.getTamanho();
                System.out.println(Thread.currentThread().getName() + " size: " + tamanho);
            });
        }
        
        try {
            Thread.sleep(1000);  // Aguarda tamanho
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Testa remoção
        System.out.println("\n=== REMOVENDO VALORES ===");
        for (int i = 0; i < 3; i++) {
            final int index = i;
            executor.submit(() -> lista.removeValor(index));
        }
        
        executor.shutdown();
    }
}
