public class Main {

    public static void main(String[] args) {

        ChatMediator sala = new ChatSala();

        Usuario joao = new UsuarioChat(sala, "João");
        Usuario maria = new UsuarioChat(sala, "Maria");
        Usuario rafaela = new UsuarioChat(sala, "Rafaela");

        sala.adicionarUsuario(joao);
        sala.adicionarUsuario(maria);
        sala.adicionarUsuario(rafaela);

        joao.enviar("Olá pessoal!");
        System.out.println();

        maria.enviar("Oi João!");
    }
}