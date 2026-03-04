public class SmartTvPlayer implements IPlay{
    @Override
    public void reproduzir() {
        System.out.println("Reproduzindo via SmartTvPlayer");
    }

    @Override
    public void pausar() {
        System.out.println("Pausando via SmartTvPlayer");
    }

    @Override
    public void parar() {
        System.out.println("Parando via SmartTvPlayer");
    }
}
