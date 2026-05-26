public class UsuarioTest {
    public static void main(String[] args) throws CloneNotSupportedException {

        Preferencias preferenciasPadrao = new Preferencias("Escuro", "Português", true);
        Usuario usuarioOriginal = new Usuario(1, "Isabella", preferenciasPadrao);

        Usuario clone1 = usuarioOriginal.clone();

        Usuario clone2 = usuarioOriginal.clone();
        clone2.setNome("Maria");

        Usuario clone3 = usuarioOriginal.clone();
        clone3.getPreferencias().setTema("Claro");

        Usuario clone4 = usuarioOriginal.clone();
        clone4.getPreferencias().setIdioma("Inglês");
        clone4.getPreferencias().setNotificacoesAtivas(false);

        Usuario clone5 = usuarioOriginal.clone();
        clone5.setNome("João");
        clone5.getPreferencias().setTema("Colorido");
        clone5.getPreferencias().setIdioma("Espanhol");
        clone5.getPreferencias().setNotificacoesAtivas(true);

        System.out.println("=== USUÁRIO ORIGINAL ===");
        System.out.println(usuarioOriginal);

        System.out.println("\n=== CLONES ===");
        System.out.println("Clone1 (sem alterações): " + clone1);
        System.out.println("Clone2 (nome alterado): " + clone2);
        System.out.println("Clone3 (tema alterado): " + clone3);
        System.out.println("Clone4 (idioma e notificações alterados): " + clone4);
        System.out.println("Clone5 (tudo alterado): " + clone5);
        
        System.out.println("\n=== TESTE DE INDEPENDÊNCIA ===");
        clone3.getPreferencias().setTema("Minimalista");
        System.out.println("Clone3 atualizado: " + clone3);
        System.out.println("Original continua intacto: " + usuarioOriginal);
    }
}
