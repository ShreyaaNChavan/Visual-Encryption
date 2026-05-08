
package cs_mp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class CS_MP {

    public static void operate(int key) {

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.showOpenDialog(null);
        File file = fileChooser.getSelectedFile();

        try {
            FileInputStream fis = new FileInputStream(file);
            byte[] data = new byte[fis.available()];
            fis.read(data);
            int i = 0;
            for (byte b : data) {
                System.out.print(b + " ");
                data[i] = (byte) (b ^ key);
                i++;
            }

            FileOutputStream fos = new FileOutputStream(file);
            fos.write(data);
            fos.close();
            fis.close();
            JOptionPane.showMessageDialog(null, "Done");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String args[]) {

        JFrame f = new JFrame();
        f.setTitle("Image Operation");
        f.setSize(400, 400);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Font font = new Font("Roboto", Font.BOLD, 25);
        
        JButton button = new JButton("Open Image");
        button.setFont(font);

        JTextField textfield = new JTextField(10);
        textfield.setFont(font);

        f.setLayout(new FlowLayout());

        f.add(button);
        f.add(textfield);

        button.addActionListener(e -> {
            System.out.println("Hii");
            String text = textfield.getText();
            int key = Integer.parseInt(text);
            operate(key);
        });

        f.setVisible(true);
    }
}