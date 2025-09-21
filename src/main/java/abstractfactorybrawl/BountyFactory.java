package abstractfactorybrawl;

public final class BountyFactory implements GameFactory {
    @Override
    public Mode createMode() { return new BountyMode(); }

    @Override
    public Reward createReward() { return new StarReward(); }
}
