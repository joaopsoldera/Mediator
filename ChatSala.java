import java.util.ArrayList;
import java.util.List;

public class ChatSala implements ChatMediator {

    private List<Usuario> usuarios;

    public ChatSala() {
        usuarios = new ArrayList<>();
    }

    @Override
    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    @Override
    public void enviarMensagem(String mensagem, Usuario remetente) {

        for (Usuario u : usuarios) {

            // n envia a msg pra quem a mandou
            if (u != remetente) {
                u.receberMensagem(mensagem, remetente);
            }
        }
    }
}