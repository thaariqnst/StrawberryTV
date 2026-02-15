package members;

import content.Content;

public class PremiumMember extends Member {

    public PremiumMember(String name, double balance) {
        super(name, balance);
    }

    @Override
    public void watch(Content content) {
        System.out.println(name + " (Premium) is watching " + content.getType() + ": " + content.getTitle());
    }
}
