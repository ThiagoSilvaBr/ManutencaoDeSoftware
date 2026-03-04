public class MobilePlayer implements IPlay, Baixavel{
    @Override
    public void reproduzir() {
        System.out.println("Reproduzindo via MobilePlayer");
    }

    @Override
    public void pausar() {
        System.out.println("Pausando via MobilePlayer");
    }

    @Override
    public void parar() {
        System.out.println("Parando via MobilePlayer");
    }

    @Override
    public void baixavel(){
        System.out.println("Baixando via MobilePlayer");
    }
}
