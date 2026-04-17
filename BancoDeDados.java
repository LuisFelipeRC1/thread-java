import java.util.concurrent.locks.ReentrantReadWriteLock;

public class BancoDeDados {
    
    private int valor = 0;
    private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();

    public  int lerValor(){
        rwLock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " reading: " + valor);
            Thread.sleep(1000);
            return valor;

        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
            return -1;
        }
        finally{
            rwLock.readLock().unlock();
        }
    }

    public  void alterarValor(int current){
        rwLock.writeLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + "writing" + current);
            Thread.sleep(2000);
            valor = current;
        } catch (Exception e) {
           Thread.currentThread().interrupt();
        }
        finally{
            rwLock.writeLock().unlock();
        }
    }
}
