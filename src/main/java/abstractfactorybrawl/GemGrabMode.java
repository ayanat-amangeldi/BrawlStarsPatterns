package abstractfactorybrawl;

public final class GemGrabMode implements Mode {
    @Override
    public void start() {
        System.out.println("Starting Gem Grab: collect and hold 10 gems to win!");
    }
}
