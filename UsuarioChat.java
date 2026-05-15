public class UsuarioChat extends Usuario {

    public UsuarioChat(ChatMediator mediator, String nome) {
        super(mediator, nome);
    }

    @Override
    public void enviar(String mensagem) {

        System.out.println(this.nome + " enviou: " + mensagem);

        mediator.enviarMensagem(mensagem, this);
    }

    @Override
    public void receberMensagem(String mensagem, Usuario remetente) {

        System.out.println(
            this.nome + " recebeu de "
            + remetente.nome + ": "
            + mensagem
        );
    }
}