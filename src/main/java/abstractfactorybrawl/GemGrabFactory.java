package abstractfactorybrawl;

public final class GemGrabFactory implements GameFactory {
    @Override
    public Mode createMode() { return new GemGrabMode(); }

    @Override
    public Reward createReward() { return new GemReward(); }
}
