package padroescomportamentais.templatemethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioComumTest {

    @Test
    void deveRetornarAutenticado() {
        UsuarioComum usuario = new UsuarioComum();
        usuario.setSenhaCadastrada("123456");
        usuario.setSenhaInformada("123456");
        assertEquals("Autenticado", usuario.verificarAutenticacao());
    }

    @Test
    void deveRetornarNaoAutenticado() {
        UsuarioComum usuario = new UsuarioComum();
        usuario.setSenhaCadastrada("123456");
        usuario.setSenhaInformada("654321");
        assertEquals("Nao Autenticado", usuario.verificarAutenticacao());
    }

    @Test
    void deveRetornarInformacoes() {
        UsuarioComum usuario = new UsuarioComum();
        usuario.setSenhaCadastrada("123456");
        usuario.setSenhaInformada("654321");
        usuario.setLogin("marcelo");
        usuario.setId(2);
        assertEquals("Usuario{id=2, login='marcelo', resultado=Nao Autenticado}", usuario.getInformacoes());
    }
}
