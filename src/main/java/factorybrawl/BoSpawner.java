package factorybrawl;

public final class BoSpawner extends BrawlerSpawner {
    @Override protected Brawler create() { return new Bo(); }
}
