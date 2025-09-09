package threads;

import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.boot.autoconfigure.pulsar.PulsarProperties;

public class ThreadsBasic {

    public static void main(String[] args){
        System.out.println(Thread.currentThread().getName());

        for(int i=0; i<10; i++){

            //ananonymous class

            new Thread("" + i){
                public void run(){

                    //thread sleeps for 1 second

                    try{
                        Thread.sleep(1000);
                    }catch(Exception e){System.out.println(e);}
                    System.out.println("Thread: " + getName() + " running");
                }
            }.start();
        }
    }
}
