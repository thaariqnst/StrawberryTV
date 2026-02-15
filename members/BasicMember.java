package members;

import content.*;

public class BasicMember extends RegularMember {

    public BasicMember(String name, double balance) {
        super(name, balance);
    }

    @Override
    public void watch(Content content) {
        if (content instanceof ShortDrama) {
            // Basic members use coins for ShortDrama just like Regular members
            super.watch(content);
        } else if (content instanceof TVSeries || content instanceof Documentary) {
            System.out.println(name + " (Basic) is watching " + content.getType() + ": " + content.getTitle());
        } else if (content instanceof Movie) {
            Movie movie = (Movie) content;
            if (balance >= movie.getRentPrice()) {
                balance -= movie.getRentPrice();
                System.out.println(name + " (Basic) is watching Movie: " + movie.getTitle());
                System.out.println("Rent deducted: Rp " + movie.getRentPrice() + ". Remaining Balance: Rp " + balance);
            } else {
                System.out.println(
                        name + " (Basic) failed to watch Movie " + movie.getTitle() + ". Insufficient balance.");
            }
        } else {
            System.out.println(name + " (Basic) cannot watch " + content.getType() + ".");
        }
    }
}
