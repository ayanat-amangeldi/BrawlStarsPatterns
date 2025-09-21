package abstractfactorybrawl;

public final class GoldReward implements Reward {
    @Override
    public void give(String brawlerName) {
        System.out.println(brawlerName + " receives shiny gold bars!");
    }
}
