public class SingletonDesignPatternDemo {
    public static void main(String[] args) {
        // Eager Initialization
        EagerSingleton eager1 = EagerSingleton.getInstance();
        EagerSingleton eager2 = EagerSingleton.getInstance();
        System.out.println("Eager: " + (eager1 == eager2));

        // Lazy Initialization (not thread-safe)
        LazySingleton lazy1 = LazySingleton.getInstance();
        LazySingleton lazy2 = LazySingleton.getInstance();
        System.out.println("Lazy: " + (lazy1 == lazy2));

        // Thread-safe Singleton
        ThreadSafeSingleton ts1 = ThreadSafeSingleton.getInstance();
        ThreadSafeSingleton ts2 = ThreadSafeSingleton.getInstance();
        System.out.println("Thread Safe: " + (ts1 == ts2));

        // Double-checked locking Singleton
        DoubleCheckedSingleton dc1 = DoubleCheckedSingleton.getInstance();
        DoubleCheckedSingleton dc2 = DoubleCheckedSingleton.getInstance();
        System.out.println("Double Checked: " + (dc1 == dc2));

        // Enum Singleton
        EnumSingleton enum1 = EnumSingleton.INSTANCE;
        EnumSingleton enum2 = EnumSingleton.INSTANCE;
        System.out.println("Enum: " + (enum1 == enum2));
    }
}

// 1. Eager Initialization
// Instance is created at the time of class loading.
// Simple and thread-safe, but may create instance even if not used.
class EagerSingleton {
    private static final EagerSingleton instance = new EagerSingleton();
    private EagerSingleton() {}
    public static EagerSingleton getInstance() {
        return instance;
    }
}

// 2. Lazy Initialization (not thread-safe)
// Instance is created only when requested for the first time.
// Not thread-safe; multiple threads may create multiple instances.
class LazySingleton {
    private static LazySingleton instance;
    private LazySingleton() {}
    public static LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }
}

// 3. Thread-safe Singleton (synchronized method)
// Thread-safe by synchronizing the getInstance() method.
// Slower due to synchronization overhead.
class ThreadSafeSingleton {
    private static ThreadSafeSingleton instance;
    private ThreadSafeSingleton() {}
    public static synchronized ThreadSafeSingleton getInstance() {
        if (instance == null) {
            instance = new ThreadSafeSingleton();
        }
        return instance;
    }
}

// 4. Double-checked locking Singleton
// Reduces the overhead of synchronized by checking twice.
// Uses volatile to ensure visibility of changes to variables across threads.
class DoubleCheckedSingleton {
    private static volatile DoubleCheckedSingleton instance;
    private DoubleCheckedSingleton() {}
    public static DoubleCheckedSingleton getInstance() {
        if (instance == null) {
            synchronized (DoubleCheckedSingleton.class) {
                if (instance == null) {
                    instance = new DoubleCheckedSingleton();
                }
            }
        }
        return instance;
    }
}

// 5. Enum Singleton
// Best way to implement Singleton in Java.
// Handles serialization and thread-safety automatically.
enum EnumSingleton {
    INSTANCE;
    // methods can be added here
}