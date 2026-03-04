public class Main{
    public static void main(String[] args) {
            IPlay play = new BrowserPlayer();
            SessaoStreaming sessaoStreaming = new SessaoStreaming(play);
    }
}