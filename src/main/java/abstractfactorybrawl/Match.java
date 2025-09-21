package abstractfactorybrawl;

public final class Match {
    private final Mode mode;
    private final Reward reward;

    public Match(GameFactory factory) {
        this.mode = factory.createMode();
        this.reward = factory.createReward();
    }

    public void play(String brawlerName) {
        mode.start();
        reward.give(brawlerName);
    }
}
