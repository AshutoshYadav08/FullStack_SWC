



class MyThread extends Thread{


    private Bank bank;

    MyThread(Bank B){
        this.bank = B;
    }

    public void run(){

        for(int i  = 0;i<2000;i++){
            bank.add(1);
        }
    }


}

class Bank{


    int balance;

    Bank(int b){
        this.balance  = b;
    }


    public synchronized void add(int amount){
        this.balance = this.balance + amount;
    }


}


public class PiggyBank {


    public static void main(String[] args){

        Bank B1 = new Bank(0);


        MyThread T1 = new MyThread(B1);
        MyThread T2 = new MyThread(B1);
        MyThread T3 = new MyThread(B1);
        MyThread T4 = new MyThread(B1);
        MyThread T5 = new MyThread(B1);

        T1.start();
        T2.start();
        T3.start();
        T4.start();
        T5.start();

        try{

            T5.join();
        }catch (Exception e){

        }

        System.out.println("final balance :" + B1.balance);

    }



    
}
