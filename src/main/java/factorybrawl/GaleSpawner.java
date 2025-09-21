package factorybrawl;

public final class GaleSpawner extends BrawlerSpawner {
    @Override protected Brawler create() { return new Gale(); }
}
