package abstractfactorybrawl;

public final class BrawlAbstractFactoryDemo {
    public static void main(String[] args) {
        Match gemGrab = new Match(new GemGrabFactory());
        gemGrab.play("Emz");

        Match bounty = new Match(new BountyFactory());
        bounty.play("Gale");

        Match heist = new Match(new HeistFactory());
        heist.play("Bo");
    }
}
