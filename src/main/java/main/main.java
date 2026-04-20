package main;

import javax.swing.JOptionPane;

public class main {

    public static void main(String[] args) {
        String[] nomes = new String[100];
        int n = Integer.parseInt(JOptionPane.showInputDialog("Digite a quatidade de alunos"));

        for(int i = 0; i < n; i++) {
            nomes[i] = JOptionPane.showInputDialog("Digite o nome [" + (i + 1) + "]");
        }
        for(int i = 0; i < n; i++) {
            System.out.println("Nome: " + i + ":" + nomes[i]);
        }
    }
}
