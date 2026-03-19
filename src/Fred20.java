//Alumno: Galicia López Alejandro
//Grupo:2808

import java.awt.Color;
import java.awt.GridLayout;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.Timer;

public class Fred20 extends JFrame {

    JButton casillas[] = new JButton[4];
    int[] secuencia = new int[6];
    Random r = new Random();

    Color[] coloresOn = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW};

    int turnoUsuario = 0;
    boolean esperandoUsuario = false;

    public Fred20() {
        setTitle("Fred20");
        setSize(300, 300);
        setDefaultCloseOperation(3);
        setLayout(new GridLayout(2, 2));

        for (int i = 0; i < casillas.length; i++) {
            casillas[i] = new JButton();
            casillas[i].setBackground(Color.LIGHT_GRAY);
            final int indice = i;
            casillas[i].addActionListener(e -> {
                if (!esperandoUsuario) return;

                casillas[indice].setBackground(coloresOn[indice]);
                Timer t = new Timer(300, ev -> casillas[indice].setBackground(Color.LIGHT_GRAY));
                t.setRepeats(false);
                t.start();

                verificarPresion(indice);
            });
            add(casillas[i]);
        }

        nuevaPartida();
    }

    public void nuevaPartida() {
        turnoUsuario = 0;
        esperandoUsuario = false;
        crearSecuencia();
        mostrarSecuencia();
    }

    public void crearSecuencia() {
        for (int i = 0; i < secuencia.length; i++) {
            secuencia[i] = r.nextInt(4);
        }
        System.out.print("Secuencia: ");
        for (int x : secuencia) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public void mostrarSecuencia() {
        Thread hilo = new Thread(() -> {
            try {
                Thread.sleep(500);
                for (int i = 0; i < secuencia.length; i++) {
                    int indice = secuencia[i];
                    casillas[indice].setBackground(coloresOn[indice]);
                    Thread.sleep(1000);
                    casillas[indice].setBackground(Color.LIGHT_GRAY);
                    Thread.sleep(300);
                }
                esperandoUsuario = true;
            } catch (Exception e) {
            }
        });
        hilo.start();
    }

    public void verificarPresion(int indice) {
        if (indice != secuencia[turnoUsuario]) {
            esperandoUsuario = false;
            int opcion = JOptionPane.showConfirmDialog(
                this,
                "¡Perdiste! Presionaste el botón incorrecto.\n¿Quieres jugar de nuevo?",
                "Game Over",
                JOptionPane.YES_NO_OPTION
            );
            if (opcion == JOptionPane.YES_OPTION) {
                nuevaPartida();
            } else {
                System.exit(0);
            }
            return;
        }

        turnoUsuario++;

        if (turnoUsuario == secuencia.length) {
            esperandoUsuario = false;
            int opcion = JOptionPane.showConfirmDialog(
                this,
                "¡Ganaste! Repetiste la secuencia correctamente.\n¿Quieres jugar de nuevo?",
                "¡Felicidades!",
                JOptionPane.YES_NO_OPTION
            );
            if (opcion == JOptionPane.YES_OPTION) {
                nuevaPartida();
            } else {
                System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        Fred20 f = new Fred20();
        f.setVisible(true);
    }
}