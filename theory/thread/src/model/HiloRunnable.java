package model;

public class HiloRunnable implements Runnable{
    @Override
    public void run() {
        for (int i = 0 ; i <= 3 ; i++){
            System.out.println("Thread id: "+Thread.currentThread().threadId() + " | i : " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
