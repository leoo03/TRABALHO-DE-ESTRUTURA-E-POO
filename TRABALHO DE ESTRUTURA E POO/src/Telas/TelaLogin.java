package Telas;

import Modelo.Usuario;
import Util.DadosSistema;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TelaLogin extends JFrame {

    private JTextField textUsuario;
    private JPasswordField textSenha;

    private JButton buttonAdministrador;
    private JButton buttonConsultor;

    public TelaLogin() {

        setTitle("Sistema de Atendimento");
        setSize(480, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(new EmptyBorder(20, 25, 20, 25));
        painelPrincipal.setBackground(new Color(245, 247, 250));

        JLabel labelTitulo = new JLabel("LOGIN DO SISTEMA", SwingConstants.CENTER);
        labelTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        labelTitulo.setForeground(new Color(40, 40, 40));
        labelTitulo.setBorder(new EmptyBorder(10, 0, 15, 0));

        JPanel painelCampos = new JPanel(new GridBagLayout());
        painelCampos.setBackground(Color.WHITE);
        painelCampos.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel labelUsuario = new JLabel("Usuário:");
        labelUsuario.setFont(new Font("Arial", Font.PLAIN, 14));
        painelCampos.add(labelUsuario, gbc);

        gbc.gridx = 1;
        textUsuario = new JTextField(18);
        textUsuario.setFont(new Font("Arial", Font.PLAIN, 14));
        painelCampos.add(textUsuario, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel labelSenha = new JLabel("Senha:");
        labelSenha.setFont(new Font("Arial", Font.PLAIN, 14));
        painelCampos.add(labelSenha, gbc);

        gbc.gridx = 1;
        textSenha = new JPasswordField(18);
        textSenha.setFont(new Font("Arial", Font.PLAIN, 14));
        painelCampos.add(textSenha, gbc);

        JPanel painelBotoes = new JPanel(new GridLayout(1, 2, 12, 0));
        painelBotoes.setBackground(new Color(245, 247, 250));
        painelBotoes.setBorder(new EmptyBorder(15, 0, 0, 0));

        buttonAdministrador = new JButton("Entrar como Administrador");
        buttonConsultor = new JButton("Entrar como Consultor");

        buttonAdministrador.setFont(new Font("Arial", Font.BOLD, 13));
        buttonConsultor.setFont(new Font("Arial", Font.BOLD, 13));

        buttonAdministrador.setBackground(new Color(52, 152, 219));
        buttonAdministrador.setForeground(Color.WHITE);
        buttonAdministrador.setFocusPainted(false);
        buttonAdministrador.setOpaque(true);

        buttonConsultor.setBackground(new Color(46, 204, 113));
        buttonConsultor.setForeground(Color.WHITE);
        buttonConsultor.setFocusPainted(false);
        buttonConsultor.setOpaque(true);

        buttonAdministrador.addActionListener(e -> entrar("Administrador"));
        buttonConsultor.addActionListener(e -> entrar("Consultor"));

        painelBotoes.add(buttonAdministrador);
        painelBotoes.add(buttonConsultor);

        painelPrincipal.add(labelTitulo, BorderLayout.NORTH);
        painelPrincipal.add(painelCampos, BorderLayout.CENTER);
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        add(painelPrincipal);
        setVisible(true);
    }

    private void entrar(String tipoSelecionado) {

        String usuario = textUsuario.getText().trim();
        String senha = new String(textSenha.getPassword()).trim();

        if (usuario.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha usuário e senha.");
            return;
        }

        Usuario usuarioSistema = DadosSistema.usuarios.buscar(usuario, senha);

        if (usuarioSistema == null) {
            JOptionPane.showMessageDialog(this, "Usuário ou senha inválidos.");
            return;
        }

        if (!usuarioSistema.getTipo().equalsIgnoreCase(tipoSelecionado)) {
            JOptionPane.showMessageDialog(this,
                    "Esse login não corresponde ao tipo selecionado.");
            return;
        }

        dispose();
        new TelaPrincipal(usuarioSistema);
    }

}//Fim da Classe
