package padroescomportamentais.templatemethod;

public class UsuarioAdministrador extends Usuario {

    private String tokenInformado;
    private String tokenEsperado;

    public String getTokenInformado() {
        return tokenInformado;
    }

    public void setTokenInformado(String tokenInformado) {
        this.tokenInformado = tokenInformado;
    }

    public String getTokenEsperado() {
        return tokenEsperado;
    }

    public void setTokenEsperado(String tokenEsperado) {
        this.tokenEsperado = tokenEsperado;
    }

    public String verificarAutenticacao() {
        if (this.validarSenha() && this.tokenEsperado != null && this.tokenEsperado.equals(this.tokenInformado)) {
            return "Autenticado";
        }
        else {
            return "Nao Autenticado";
        }
    }

    @Override
    public String getTipo() {
        return "UsuarioAdministrador";
    }
}
