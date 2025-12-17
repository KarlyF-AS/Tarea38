package eje1;

public class eje1 extends Thread{
    private String nome;

    public eje1(String nome) {
        this.nome = nome;
    }
    //Bucle para que cada hilo se itere una sola vez
    @Override
    public void run() {
        for (int i=1; i<=1; i++){
            System.out.println("Comenzando cambio "+ nome);
            try {
                //creamos la variable time para guardar el tiempo en el que duerme cada hilo
                int time = (int)(Math.random()*401)+100;
                Thread.sleep(time);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Terminado cambio de " +nome);
        }
    }
}
