import javax.swing.*;

public class ThreadNoChecks extends Thread {

    private int x;
    private JLabel label;

    public ThreadNoChecks(int x, JLabel label) {
        this.x = x;
        this.label = label;
    }

    public void run(){

        for(int i = 0; i < x; i++){

            ThreadWithChecks.change(label);

        }

    }

}
