public class SessaoStreaming {

    public SessaoStreaming(IPlay play) {
        play.reproduzir();
        play.parar();
        play.pausar();

        if(play instanceof Baixavel){
            ((Baixavel) play).baixavel();
        }
    }
}
