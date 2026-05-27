package Estrutura;

import Modelo.Usuario;

public class NoUsuario {

    private Usuario usuario;
    private NoUsuario proximo;

    public NoUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public NoUsuario getProximo() {
        return proximo;
    }

    public void setProximo(NoUsuario proximo) {
        this.proximo = proximo;
    }
}
