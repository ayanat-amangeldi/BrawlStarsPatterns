package abstractfactorybrawl;

public final class BountyMode implements Mode {
    @Override
    public void start() {
        System.out.println("Starting Bounty: eliminate enemies to earn stars!");
    }
}
