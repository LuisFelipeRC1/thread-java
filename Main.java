import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main{
    public static void main(String[] args){
        int min = 0;
        int max = 200;
        ExecutorService executor = Executors.newFixedThreadPool(5);
        int randomInt = (int)(Math.random() * (max - min + 1) + min);
        BancoDeDados db = new BancoDeDados();

        for (int i = 0; i<5;i++){
            executor.submit(() -> db.lerValor());
        }
        for (int i = 0; i<5;i++){
            executor.submit(() -> db.alterarValor(randomInt));
        }
        executor.shutdown();

    }
}