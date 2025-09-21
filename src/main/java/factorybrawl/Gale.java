package factorybrawl;

public final class Gale implements Brawler {
    @Override public String name() { return "Gale"; }
    @Override public void attack() {
        System.out.println("Gale: blows enemies back with a gust of wind!");
    }
}
