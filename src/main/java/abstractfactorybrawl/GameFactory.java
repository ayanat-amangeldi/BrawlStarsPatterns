package abstractfactorybrawl;

public interface GameFactory {
    Mode createMode();
    Reward createReward();
}
