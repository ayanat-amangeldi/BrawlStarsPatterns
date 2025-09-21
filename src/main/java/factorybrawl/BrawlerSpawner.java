package factorybrawl;

public abstract class BrawlerSpawner {
    protected abstract Brawler create();   // factory method

    public Brawler spawn() {
        Brawler b = create();
        System.out.println("Spawned: " + b.name());
        return b;
    }
}
