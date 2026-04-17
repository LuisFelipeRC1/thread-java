import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ThreadSafeArrayList<T> {

    private final List<T> listSafe = new ArrayList<>();
    private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();

    public void addValor(T valor){
        rwLock.writeLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + "adding" + valor);
            Thread.sleep(2000);
            listSafe.add(valor);
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
        finally{
            rwLock.writeLock().unlock();
        }
    }

    public T getValor(int index){
        rwLock.readLock().lock();
        try {
            Thread.sleep(1000);
            return listSafe.get(index);

        } catch (Exception e) {
            Thread.currentThread().interrupt();
            return null;
        }
        finally{
            rwLock.readLock().unlock();
        }
    }

    public int getTamanho(){
        rwLock.readLock().lock();
        try {
            Thread.sleep(1000);
            return listSafe.size();
        } catch (Exception e) {
            Thread.currentThread().interrupt();
            return -1;
        }
        finally{
            rwLock.readLock().unlock();
        }
    }

    public void removeValor(int index){
        rwLock.writeLock().lock();
        try {            
            System.out.println(Thread.currentThread().getName() + "removing" + listSafe.get(index));
            Thread.sleep(2000);
            listSafe.remove(index);
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
        finally{
            rwLock.writeLock().unlock();
        }
    }
   
}
