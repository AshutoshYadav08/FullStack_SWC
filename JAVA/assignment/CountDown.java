package assignment;



class MyThread extends Thread{

    private String name;

    MyThread(String name){
        this.name = name;
    }

    public void run(){

        for(int i = 10;i>=0;i--){
            System.out.println(i);
            try{
                Thread.sleep(1000);
            }catch(Exception e){
                
            }
        }

    }

}

public class CountDown {


    public static void main(String[] args){


        MyThread T1 = new MyThread("A");
        MyThread T2 = new MyThread("B");

        T1.start();
        try{
            T1.join();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }


        T2.start();

    }
    

}
