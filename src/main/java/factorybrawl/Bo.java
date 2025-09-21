package factorybrawl;

public final class Bo implements Brawler {
    @Override public String name() { return "Bo"; }
    @Override public void attack() {
        System.out.println("Bo: shoots explosive arrows!");
    }
}
