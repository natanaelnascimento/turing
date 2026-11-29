/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import biblioteca.Biblioteca;
import extra.Excecao.ModuloInvalidoException;
import gui.frames.BoasVindas;
import gui.frames.FazerLogin;
import gui.frames.TelaAdministrador;
import gui.frames.TelaUsuario;
import pessoas.Administrador;
import pessoas.Usuario;

/**
 *
 * @author Natan
 */
public class GuiLoader {

    public GuiLoader(Biblioteca biblioteca) throws Exception {
        setBiblioteca(biblioteca);
    }
    private Biblioteca biblioteca;
    private Usuario usuario;
    private boolean loaded = false;

    public void load() throws Exception {
        if(biblioteca.mostrarTela()) {
            BoasVindas tela = new BoasVindas(biblioteca, this);
            tela.start();
        } else {
            iniciarLogin();
        }
        loaded = true;
    }

    public void concluirLogin(Usuario usuario) throws Exception {
        if (extra.Validacao.validarUsuario(usuario) && loaded) {
            this.usuario = usuario;
            if (this.usuario instanceof Administrador) {
                TelaAdministrador tela = new TelaAdministrador(biblioteca, this);
                tela.start();
            } else if (usuario instanceof Usuario) {
                TelaUsuario tela = new TelaUsuario(biblioteca, this);
                tela.start();
            }
        } else {
            throw new ModuloInvalidoException();
        }
    }

    public void logoff() throws Exception {
        if (biblioteca.logoff()) {
            load();
        }

    }

    public void iniciarLogin() throws Exception {
        FazerLogin tela = new FazerLogin(biblioteca, GuiLoader.this);
        tela.start();
    }

    private void setBiblioteca(Biblioteca biblioteca) throws Exception {
        if (extra.Validacao.validarBiblioteca(biblioteca)) {
            this.biblioteca = biblioteca;
        }
    }
}
