package Estrutura;

import Modelo.Pessoa;

public class NoPessoa {

    private Pessoa pessoa;
    private NoPessoa proximo;

    public NoPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public NoPessoa getProximo() {
        return proximo;
    }

    public void setProximo(NoPessoa proximo) {
        this.proximo = proximo;
    }
}
