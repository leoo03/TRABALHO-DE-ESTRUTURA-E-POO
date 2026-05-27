package Telas;

import Modelo.Pessoa;
import Util.DadosSistema;

import javax.swing.*;
import java.awt.*;

public class TelaAtendimento extends JFrame {

    private JTextArea area;

    public TelaAtendimento() {
        setTitle("Atendimento");
        setSize(420, 320);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        area = new JTextArea();
        area.setEditable(false);

        JButton btnAtender = new JButton("Atender Proxima Pessoa");

        add(new JScrollPane(area), BorderLayout.CENTER);
        add(btnAtender, BorderLayout.SOUTH);

        btnAtender.addActionListener(e -> atender());

        atualizar();
        setVisible(true);
    }

    private void atender() {
        Pessoa pessoa = DadosSistema.fila.atender();

        if(pessoa == null) {
            JOptionPane.showMessageDialog(this, "Fila vazia");
        } else {
            JOptionPane.showMessageDialog(this, "Atendido: " + pessoa.toString());
            atualizar();
        }
    }

    private void atualizar() {
        String fila = DadosSistema.fila.listarFila();
        if (fila.isEmpty()) {
            area.setText("Fila vazia.");
        } else {
            area.setText(fila);
        }
    }
}
