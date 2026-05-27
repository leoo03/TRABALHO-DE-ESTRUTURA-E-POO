package Estrutura;

import Modelo.Pessoa;

public class FilaPessoas {

    private NoPessoa inicio;
    private NoPessoa fim;

    public void enfileirar(Pessoa pessoa) {
        NoPessoa novo = new NoPessoa(pessoa);

        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.setProximo(novo);
            fim = novo;
        }
    }

    public Pessoa atender() {
        if (inicio == null) {
            return null;
        }

        Pessoa pessoa = inicio.getPessoa();
        inicio = inicio.getProximo();

        if (inicio == null) {
            fim = null;
        }

        return pessoa;
    }

    public String listarFila() {
        String dados = "";
        NoPessoa atual = inicio;
        int posicao = 1;

        while (atual != null) {
            dados += posicao + " - " + atual.getPessoa().toString() + "\n";
            atual = atual.getProximo();
            posicao++;
        }

        return dados;
    }

    public boolean vazio() {
        return inicio == null;
    }
}
