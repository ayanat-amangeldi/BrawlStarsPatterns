package factorybrawl;

public final class BrawlFactoryMethodDemo {
    public static void main(String[] args) {
        BrawlerSpawner s1 = new EmzSpawner();
        BrawlerSpawner s2 = new GaleSpawner();
        BrawlerSpawner s3 = new BoSpawner();

        s1.spawn().attack();
        s2.spawn().attack();
        s3.spawn().attack();
    }
}
