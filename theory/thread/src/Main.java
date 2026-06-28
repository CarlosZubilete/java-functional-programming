import model.HiloRunnable;
import model.HiloThread;

public class Main {
    public static void main(String[] args) {

        Thread runnableOne = new Thread(new HiloRunnable());
        Thread runnableTwo = new Thread(new HiloRunnable());

        runnableOne.start();
        runnableTwo.start();
    }
}

/*
    Concurrencia (simultanea):
        - Capacidad del sistema para gestionar multiples tareas de manera simultaneamente.
        - En software, multiplos procesos (o hilos) se estan ejecutando de manera simultanea e
        independientemente.
        - En java, la manera de aplicar la concurrencia es con HILOS (Thread).

    Ciclo de vida:
        -> new Thread:
            -> start()
                -> yield()"Ejecutandose"
                    -> stop() or run()
                -> "Esperando por un recurso:
                    -> stop() or run()
            -> stop()"Terminado"
* */

/*  Paralelismo:
    - Capacidad ejecutar multiples tareas al mismo tiempo.
    - Esas multiples tareas son parte de una tareaa mas grande.
    - Es decir el paralelismos es la capacidad de ejcutar multiples tareas al mismo tiempo , pero
        que corresponde a un procesos en comun ('estan agrupadas').
    - LAS TAREAS NO SON INDEPENDIENTES COMO EN LA CONCURRENCIA.
* */

/* extends Thread
        HiloThread hiloOne = new HiloThread();
        HiloThread hiloTwo = new HiloThread();

        hiloTwo.start();
        hiloOne.start();
* */

/* implements Runnable
        Thread runnableOne = new Thread(new HiloRunnable());
        Thread runnableTwo = new Thread(new HiloRunnable());

        runnableOne.start();
        runnableTwo.start();
* */