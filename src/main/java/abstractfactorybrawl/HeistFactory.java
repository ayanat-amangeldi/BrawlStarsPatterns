package abstractfactorybrawl;

public final class HeistFactory implements GameFactory {
    @Override
    public Mode createMode() { return new HeistMode(); }

    @Override
    public Reward createReward() { return new GoldReward(); }
}
