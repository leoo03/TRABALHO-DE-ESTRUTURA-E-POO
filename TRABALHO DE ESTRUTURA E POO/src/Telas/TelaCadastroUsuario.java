package Telas;

import Modelo.Administrador;
import Modelo.Consultor;
import Util.DadosSistema;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TelaCadastroUsuario extends JFrame {

    private JTextField textId;
    private JTextField textUsuario;
    private JPasswordField textSenha;

    private JComboBox<String> comboTipo;

    private JButton buttonCadastrar;

    public TelaCadastroUsuario() {

        setTitle("Cadastro de Usuario");

        setSize(420, 350);

        setLocationRelativeTo(null);

        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout());

        painelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20)
        );

        JLabel labelTitulo = new JLabel("CADASTRO DE USUARIO",SwingConstants.CENTER);

        labelTitulo.setFont(new Font("Arial",Font.BOLD,20));

        painelPrincipal.add(labelTitulo, BorderLayout.NORTH);

        JPanel painelCampos = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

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

        painelCampos.add(new JLabel("Usuario:"), gbc
        );

        gbc.gridx = 1;

        textUsuario = new JTextField(18);

        painelCampos.add(textUsuario, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;

        painelCampos.add(new JLabel("Senha:"), gbc);

        gbc.gridx = 1;

        textSenha = new JPasswordField(18);

        painelCampos.add(textSenha, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;

        painelCampos.add(new JLabel("Tipo:"), gbc);

        gbc.gridx = 1;

        comboTipo = new JComboBox<>();

        comboTipo.addItem("Administrador");

        comboTipo.addItem("Consultor");

        painelCampos.add(comboTipo, gbc);

        painelPrincipal.add(painelCampos, BorderLayout.CENTER);

        buttonCadastrar = new JButton("Cadastrar");

        JPanel painelBotao = new JPanel();

        painelBotao.add(buttonCadastrar);

        painelPrincipal.add(painelBotao, BorderLayout.SOUTH);

        buttonCadastrar.addActionListener(e -> {

            cadastrarUsuario();

        });

        add(painelPrincipal);

        setVisible(true);

    }

    private void cadastrarUsuario() {

        String idTexto = textId.getText().trim();

        String usuario = textUsuario.getText().trim();

        String senha = new String(textSenha.getPassword()).trim();

        if (idTexto.isEmpty()
                || usuario.isEmpty()
                || senha.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Preencha todos os campos!"
            );

            return;

        }

        try {

            int id = Integer.parseInt(idTexto);

            String tipo = comboTipo.getSelectedItem()
                            .toString();

            if (tipo.equals("Administrador")) {

                DadosSistema.usuarios.inserir(new Administrador(id, usuario, senha));

            } else {

                DadosSistema.usuarios.inserir(new Consultor(id, usuario, senha));

            }

            JOptionPane.showMessageDialog(this, "Usuario cadastrado com sucesso!");

            textId.setText("");

            textUsuario.setText("");

            textSenha.setText("");

            comboTipo.setSelectedIndex(0);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "ID invalido!");

        }

    }

}//Fim da Classe