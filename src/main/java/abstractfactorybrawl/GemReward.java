package abstractfactorybrawl;

public final class GemReward implements Reward {
    @Override
    public void give(String brawlerName) {
        System.out.println(brawlerName + " receives 100 gems as a reward!");
    }
}
