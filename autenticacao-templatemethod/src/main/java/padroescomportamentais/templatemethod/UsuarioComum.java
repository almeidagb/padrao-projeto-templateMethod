package padroescomportamentais.templatemethod;

public class UsuarioComum extends Usuario {

    public String verificarAutenticacao() {
        if (this.validarSenha()) {
            return "Autenticado";
        }
        else {
            return "Nao Autenticado";
        }
    }

}
