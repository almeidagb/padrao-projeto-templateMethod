package padroescomportamentais.templatemethod;

public abstract class Usuario {

    private int id;
    protected String login;
    private String senhaInformada;
    private String senhaCadastrada;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenhaInformada() {
        return senhaInformada;
    }

    public void setSenhaInformada(String senhaInformada) {
        this.senhaInformada = senhaInformada;
    }

    public String getSenhaCadastrada() {
        return senhaCadastrada;
    }

    public void setSenhaCadastrada(String senhaCadastrada) {
        this.senhaCadastrada = senhaCadastrada;
    }

    public boolean validarSenha() {
        return this.senhaCadastrada != null && this.senhaCadastrada.equals(this.senhaInformada);
    }

    public abstract String verificarAutenticacao();

    public String getTipo() {
        return "Usuario";
    }

    public String getInformacoes() {
        return getTipo() + "{" +
                "id=" + this.id +
                ", login='" + this.login + '\'' +
                ", resultado=" + this.verificarAutenticacao() +
                '}';
    }
}
