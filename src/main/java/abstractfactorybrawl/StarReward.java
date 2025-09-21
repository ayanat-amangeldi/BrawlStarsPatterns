package abstractfactorybrawl;

public final class StarReward implements Reward {
    @Override
    public void give(String brawlerName) {
        System.out.println(brawlerName + " receives golden star points!");
    }
}

