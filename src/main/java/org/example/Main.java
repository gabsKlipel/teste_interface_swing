package org.example;
import javax.swing.*;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main{
    public static void main (String[] args){
        JFrame blocoDeTexto = new JFrame("teste");
        blocoDeTexto.setSize(500,300);
        blocoDeTexto.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        blocoDeTexto.setVisible(true);
        JLabel label = new JLabel("Nome do ususario: ");

        JButton botao = new JButton("me aperte");

        botao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                label.setText("texto de teste");
            }
        });

        blocoDeTexto.add(botao);
        blocoDeTexto.add(label);
    }
}