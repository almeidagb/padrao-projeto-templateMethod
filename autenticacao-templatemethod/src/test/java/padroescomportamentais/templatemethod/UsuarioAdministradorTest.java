package padroescomportamentais.templatemethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioAdministradorTest {

    @Test
    void deveRetornarAutenticado() {
        UsuarioAdministrador usuario = new UsuarioAdministrador();
        usuario.setSenhaCadastrada("123456");
        usuario.setSenhaInformada("123456");
        usuario.setTokenEsperado("998877");
        usuario.setTokenInformado("998877");
        assertEquals("Autenticado", usuario.verificarAutenticacao());
    }

    @Test
    void deveRetornarNaoAutenticado() {
        UsuarioAdministrador usuario = new UsuarioAdministrador();
        usuario.setSenhaCadastrada("123456");
        usuario.setSenhaInformada("123456");
        usuario.setTokenEsperado("998877");
        usuario.setTokenInformado("000000");
        assertEquals("Nao Autenticado", usuario.verificarAutenticacao());
    }

    @Test
    void deveRetornarInformacoes() {
        UsuarioAdministrador usuario = new UsuarioAdministrador();
        usuario.setSenhaCadastrada("123456");
        usuario.setSenhaInformada("123456");
        usuario.setTokenEsperado("998877");
        usuario.setTokenInformado("998877");
        usuario.setLogin("marco");
        usuario.setId(1);
        assertEquals("UsuarioAdministrador{id=1, login='marco', resultado=Autenticado}", usuario.getInformacoes());
    }
}
