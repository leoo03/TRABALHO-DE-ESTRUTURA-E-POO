package Util;

import Estrutura.FilaPessoas;
import Estrutura.ListaUsuarios;
import Modelo.Administrador;
import Modelo.Consultor;
import Modelo.Pessoa;

public class DadosSistema {

    public static ListaUsuarios usuarios = new ListaUsuarios();
    public static FilaPessoas fila = new FilaPessoas();

    static {
        usuarios.inserir(new Administrador(1, "BRUNO", "123"));
        usuarios.inserir(new Consultor(2, "LEO", "123"));

        fila.enfileirar(new Pessoa(1, "Leo", "40029822", "leozinho@gmail.com"));
        fila.enfileirar(new Pessoa(2, "Alane", "08007110", "alane@gmail.com"));
    }
}
