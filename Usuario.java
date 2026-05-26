public class Usuario implements Cloneable {
    private int id;
    private String nome;
    private Preferencias preferencias;

    public Usuario(int id, String nome, Preferencias preferencias) {
        this.id = id;
        this.nome = nome;
        this.preferencias = preferencias;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Preferencias getPreferencias() {
        return preferencias;
    }

    public void setPreferencias(Preferencias preferencias) {
        this.preferencias = preferencias;
    }

    @Override
    public Usuario clone() throws CloneNotSupportedException {
        Usuario usuarioClone = (Usuario) super.clone();
        usuarioClone.preferencias = (Preferencias) usuarioClone.preferencias.clone();
        return usuarioClone;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", preferencias=" + preferencias +
                '}';
    }
}