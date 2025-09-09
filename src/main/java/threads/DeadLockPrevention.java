package threads;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.TimeUnit;
import java.util.HashMap;
import java.util.Map;

public class DeadLockPrevention {
    public static void main(String[] args) {
        final String resource1 = "foo";
        final String resource2 = "bar";

        // Create lock mapping for string resources
        final Map<String, ReentrantLock> lockMap = new HashMap<>();
        lockMap.put(resource1, new ReentrantLock());
        lockMap.put(resource2, new ReentrantLock());

        // Sort keys for consistent lock ordering
        final String first = resource1.compareTo(resource2) < 0 ? resource1 : resource2;
        final String second = resource1.compareTo(resource2) < 0 ? resource2 : resource1;

        Thread t1 = new Thread(() -> {
            try {
                if (lockMap.get(first).tryLock(100, TimeUnit.MILLISECONDS)) {
                    System.out.println("Thread 1: locked " + first);
                    try {
                        Thread.sleep(100);
                        if (lockMap.get(second).tryLock(100, TimeUnit.MILLISECONDS)) {
                            try {
                                System.out.println("Thread 1: locked " + second);
                            } finally {
                                lockMap.get(second).unlock();
                            }
                        } else {
                            System.out.println("Thread 1: could not lock " + second);
                        }
                    } finally {
                        lockMap.get(first).unlock();
                    }
                } else {
                    System.out.println("Thread 1: could not lock " + first);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                if (lockMap.get(first).tryLock(100, TimeUnit.MILLISECONDS)) {
                    System.out.println("Thread 2: locked " + first);
                    try {
                        Thread.sleep(100);
                        if (lockMap.get(second).tryLock(100, TimeUnit.MILLISECONDS)) {
                            try {
                                System.out.println("Thread 2: locked " + second);
                            } finally {
                                lockMap.get(second).unlock();
                            }
                        } else {
                            System.out.println("Thread 2: could not lock " + second);
                        }
                    } finally {
                        lockMap.get(first).unlock();
                    }
                } else {
                    System.out.println("Thread 2: could not lock " + first);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        t1.start();
        t2.start();
    }
}
