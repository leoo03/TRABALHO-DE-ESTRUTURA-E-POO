package Telas;

import Modelo.Pessoa;
import Util.DadosSistema;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TelaCadastroPessoa extends JFrame {

    private JTextField textId;
    private JTextField textNome;
    private JTextField textTelefone;
    private JTextField textEmail;

    private JButton buttonCadastrar;

    public TelaCadastroPessoa() {

        setTitle("Cadastro de Pessoa");

        setSize(420,380);

        setLocationRelativeTo(null);

        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout());

        painelPrincipal.setBorder(new EmptyBorder(20,20,20,20)
        );

        JLabel labelTitulo = new JLabel("CADASTRO DE PESSOA", SwingConstants.CENTER);

        labelTitulo.setFont(new Font("Arial", Font.BOLD, 20)
        );

        painelPrincipal.add(labelTitulo, BorderLayout.NORTH
        );

        JPanel painelCampos = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10,10,10,10);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;

        painelCampos.add(new JLabel("ID:"), gbc
        );

        gbc.gridx = 1;

        textId = new JTextField(18);

        painelCampos.add(textId, gbc
        );

        gbc.gridx = 0;
        gbc.gridy = 1;

        painelCampos.add(
                new JLabel("Nome:"),
                gbc
        );

        gbc.gridx = 1;

        textNome =
                new JTextField(18);

        painelCampos.add(
                textNome,
                gbc
        );

        gbc.gridx = 0;
        gbc.gridy = 2;

        painelCampos.add(new JLabel("Telefone:"), gbc
        );

        gbc.gridx = 1;

        textTelefone = new JTextField(18);

        painelCampos.add(textTelefone, gbc
        );

        gbc.gridx = 0;
        gbc.gridy = 3;

        painelCampos.add(new JLabel("Email:"), gbc
        );

        gbc.gridx = 1;

        textEmail = new JTextField(18);

        painelCampos.add(textEmail, gbc
        );

        painelPrincipal.add(painelCampos, BorderLayout.CENTER
        );

        buttonCadastrar = new JButton("Cadastrar");

        JPanel painelBotao = new JPanel();

        painelBotao.add(buttonCadastrar);

        painelPrincipal.add(painelBotao, BorderLayout.SOUTH);

        buttonCadastrar.addActionListener(e -> {cadastrarPessoa();

        });

        add(painelPrincipal);

        setVisible(true);

    }

    private void cadastrarPessoa() {

        String idTexto = textId.getText().trim();

        String nome = textNome.getText().trim();

        String telefone = textTelefone.getText().trim();

        String email = textEmail.getText().trim();

        if(idTexto.isEmpty()
                || nome.isEmpty()
                || telefone.isEmpty()
                || email.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Preencha todos os campos!"
            );

            return;

        }

        try {

            int id = Integer.parseInt(idTexto);

            Pessoa pessoa = new Pessoa(id, nome, telefone, email);

            DadosSistema.fila.enfileirar(pessoa);

            JOptionPane.showMessageDialog(this, "Pessoa cadastrada com sucesso!");

            textId.setText("");

            textNome.setText("");

            textTelefone.setText("");

            textEmail.setText("");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "ID invalido!");

        }

    }

}//Fim da Classe