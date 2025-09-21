package abstractfactorybrawl;

public final class HeistMode implements Mode {
    @Override
    public void start() {
        System.out.println("Starting Heist: destroy the enemy's safe to win!");
    }
}
