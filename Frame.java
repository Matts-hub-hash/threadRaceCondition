import javax.swing.*;

public class Frame extends JFrame {

    private final JPanel panel = new JPanel();

    private final JButton noChecks = new JButton("Crea 5 thread senza controlli");
    private final JButton checks = new JButton("Crea 5 thread con controlli di race condition");

    private final JLabel contatore = new JLabel("Contatore: 50000000000");

    private final JButton azzera = new JButton("AZZERA");

    private boolean[] occupato = new boolean[]{false};

    public Frame() {

        add(panel);

        panel.add(noChecks);
        noChecks.addActionListener(e -> {
            ThreadNoChecks[] arr = new ThreadNoChecks[5];

            for(int i = 0; i < arr.length; i++) arr[i] = new ThreadNoChecks(10000, contatore);

            for(int i = 0; i < arr.length; i++) arr[i].start();

            for(int i = 0; i < arr.length; i++) {
                try {
                    arr[i].join();
                } catch (InterruptedException ex) {
                    throw new RuntimeException(ex);
                }
            }

        });
        panel.add(checks);
        checks.addActionListener(e -> {
            ThreadWithChecks[] arr = new ThreadWithChecks[5];

            for(int i = 0; i < arr.length; i++) arr[i] = new ThreadWithChecks(10000, contatore, occupato);

            for(int i = 0; i < arr.length; i++) arr[i].start();

            for(int i = 0; i < arr.length; i++) {
                try {
                    arr[i].join();
                } catch (InterruptedException ex) {
                    throw new RuntimeException(ex);
                }
            }

        });

        panel.add(contatore);
        panel.add(azzera);
        azzera.addActionListener(e -> setNameJLabel());

    }

    public void setNameJLabel(){
        contatore.setText("Contatore: 0");
    }

}
