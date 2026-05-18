package ReaderWriter.withStandardLibrary;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Function;

//The key properties of reader-writer locks:
//Shared access: Multiple readers can hold the lock simultaneously
//Exclusive access: Writers have sole access, blocking all readers and other writers
//No mixing: Reads and writes never happen at the same time
//Higher throughput: When reads dominate, parallelism is preserved
public class ThreadSafeCache<K, V> {
    private final Map<K, V> cache = new HashMap<>();
    private final ReadWriteLock lock = new ReentrantReadWriteLock();


    public V get(K key){
        lock.readLock().lock();
        try {
            return cache.get(key);
        } finally {
            lock.readLock().unlock();
        }
    }

    public void put(K key, V value){
        lock.writeLock().lock();
        try {
            cache.put(key, value);
        }
        finally {
            lock.writeLock().unlock();
        }
    }

    public V computeIfAbsent(K key, Function<K, V> loader) {
        //First try read lock
        lock.readLock().lock();
        try {
            V value = cache.get(key);
            if(value != null) {
                return value;
            }
        }
        finally {
            lock.readLock().unlock();
        }

        //need to compute acquire write lock
        lock.writeLock().lock();
        try {
            //Double check another thread might have computed
            V value = cache.get(key);
            if(value != null){
                return value;
            }

            value = loader.apply(key);
            cache.put(key, value);
            return value;
        }
        finally {
            lock.writeLock().unlock();
        }
    }
}
