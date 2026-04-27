import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Random;

public class Main extends JPanel {

    private int[] array;
    private final int SIZE = 30;
    private final int DELAY = 50;

    public Main() {
        generateArray();
    }

    private void generateArray() {
        array = new int[SIZE];
        Random rand = new Random();
        for (int i = 0; i < SIZE; i++) {
            array[i] = rand.nextInt(200) + 10;
        }
        repaint();
    }

    private void drawArray(Graphics g) {
        int width = getWidth();
        int height = getHeight();
        int barWidth = width / array.length;

        for (int i = 0; i < array.length; i++) {
            int x = i * barWidth;
            int y = height - array[i];
            g.fillRect(x, y, barWidth - 2, array[i]);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawArray(g);
    }

    private void sleep() {
        try {
            Thread.sleep(DELAY);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void bubbleSort() {
        new Thread(() -> {
            for (int i = 0; i < array.length; i++) {
                for (int j = 0; j < array.length - i - 1; j++) {
                    if (array[j] > array[j + 1]) {
                        int temp = array[j];
                        array[j] = array[j + 1];
                        array[j + 1] = temp;
                    }
                    repaint();
                    sleep();
                }
            }
        }).start();
    }

    public void selectionSort() {
        new Thread(() -> {
            for (int i = 0; i < array.length; i++) {
                int min = i;
                for (int j = i + 1; j < array.length; j++) {
                    if (array[j] < array[min]) {
                        min = j;
                    }
                    repaint();
                    sleep();
                }
                int temp = array[i];
                array[i] = array[min];
                array[min] = temp;
            }
        }).start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Sorting Visualization");
        Main panel = new Main();

        frame.setSize(800, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel, BorderLayout.CENTER);

        JPanel controls = new JPanel();

        JButton generateBtn = new JButton("Generate");
        JButton bubbleBtn = new JButton("Bubble Sort");
        JButton selectionBtn = new JButton("Selection Sort");

        generateBtn.addActionListener((ActionEvent e) -> panel.generateArray());
        bubbleBtn.addActionListener((ActionEvent e) -> panel.bubbleSort());
        selectionBtn.addActionListener((ActionEvent e) -> panel.selectionSort());

        controls.add(generateBtn);
        controls.add(bubbleBtn);
        controls.add(selectionBtn);

        frame.add(controls, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
