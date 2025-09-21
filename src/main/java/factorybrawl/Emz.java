package factorybrawl;

public final class Emz implements Brawler {
    @Override public String name() { return "Emz"; }
    @Override public void attack() {
        System.out.println("Emz: sprays toxic hair spray!");
    }
}
