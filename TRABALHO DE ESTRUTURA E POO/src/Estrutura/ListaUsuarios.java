package Estrutura;

import Modelo.Usuario;

public class ListaUsuarios {

    private NoUsuario inicio;

    public void inserir(Usuario usuario) {
        NoUsuario novo = new NoUsuario(usuario);

        if (inicio == null) {
            inicio = novo;
        } else {
            NoUsuario atual = inicio;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(novo);
        }
    }

    public Usuario buscar(String nomeUsuario, String senha) {
        NoUsuario atual = inicio;

        while (atual != null) {
            if (atual.getUsuario().login(nomeUsuario, senha)) {
                return atual.getUsuario();
            }
            atual = atual.getProximo();
        }
        return null;
    }

    public boolean existeNomeUsuario(String nomeUsuario) {
        NoUsuario atual = inicio;

        while (atual != null) {
            if (atual.getUsuario().getNomeUsuario().equalsIgnoreCase(nomeUsuario)) {
                return true;
            }
            atual = atual.getProximo();
        }

        return false;
    }

    public String listar() {
        String dados = "";
        NoUsuario atual = inicio;

        while (atual != null) {
            dados += atual.getUsuario().getId() + " - " + atual.getUsuario().getNomeUsuario() + "\n";
            atual = atual.getProximo();
        }

        return dados;
    }

    public boolean vazio() {
        return inicio == null;
    }
}
