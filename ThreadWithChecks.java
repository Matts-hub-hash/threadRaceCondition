import javax.swing.*;

public class ThreadWithChecks extends Thread {

    private int limite;
    private JLabel label;
    private boolean[] occupato;

    private int x = 0;

    public ThreadWithChecks(int limite, JLabel label, boolean[] occupato) {
        this.limite = limite;
        this.label = label;
        this.occupato = occupato;
    }

    public void run(){

        while(x < limite) {

            if(occupato[0]){
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }else{
                occupato[0] = true;

                change(label);

                x++;
                occupato[0] = false;
            }


        }

    }

    static void change(JLabel label){
        String num = "";

        for(int j = 11; j < label.getText().length(); j++){
            num += label.getText().charAt(j);
        }

        int y = Integer.parseInt(num);
        y++;

        label.setText("Contatore: " + y);

    }


}
