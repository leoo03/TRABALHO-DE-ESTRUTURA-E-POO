package Telas;

import Util.DadosSistema;

import javax.swing.*;
import java.awt.*;

public class TelaFila extends JFrame {

    private JTextArea area;

    public TelaFila() {
        setTitle("Fila de Atendimento");
        setSize(420, 320);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        area = new JTextArea();
        area.setEditable(false);

        add(new JScrollPane(area), BorderLayout.CENTER);

        JButton btnAtualizar = new JButton("Atualizar");
        add(btnAtualizar, BorderLayout.SOUTH);

        btnAtualizar.addActionListener(e -> atualizar());

        atualizar();
        setVisible(true);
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
