public class Preferencias implements Cloneable {
    private String tema;
    private String idioma;
    private boolean notificacoesAtivas;

    public Preferencias(String tema, String idioma, boolean notificacoesAtivas) {
        this.tema = tema;
        this.idioma = idioma;
        this.notificacoesAtivas = notificacoesAtivas;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public boolean isNotificacoesAtivas() {
        return notificacoesAtivas;
    }

    public void setNotificacoesAtivas(boolean notificacoesAtivas) {
        this.notificacoesAtivas = notificacoesAtivas;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "Preferencias{" +
                "tema='" + tema + '\'' +
                ", idioma='" + idioma + '\'' +
                ", notificacoesAtivas=" + notificacoesAtivas +
                '}';
    }
}
