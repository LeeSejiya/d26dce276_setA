package club.app;

import club.model.*;

public class Main {
    public static void main(String[] args) {
       
        Membership[] list = new Membership[4];
        list[0] = new BasicMembership("Asha", 3);
        list[1] = new BasicMembership("Ravi");
        list[2] = new PremiumMembership("Meera", 6);
        list[3] = new PremiumMembership("Karan", 12);
        for (Membership m : list) {
            System.out.println("Created: " + m.receipt());
        }

        
        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

       
        String[] names = {"Meera", "Meera", "Karan", "Asha"};
        int[] days = {20, 15, 30, 10};
        for (int i = 0; i < names.length; i++) {
            for (Membership m : list) {
                if (m.getName().equals(names[i])) {
                    if (m instanceof Freezable) {
                        Freezable f = (Freezable) m;
                        try {
                            f.freeze(days[i]);
                            System.out.println(m.getName() + ": frozen "
                                + f.getFrozenDays() + " day(s)");
                        } catch (FreezeLimitException e) {
                            System.out.println(m.getName() + ": " + e.getMessage());
                        }
                    } else {
                        System.out.println(m.getName()
                            + ": freezing not available for " + m.type());
                    }
                }
            }
        }

        double total = 0;
        for (Membership m : list) {
            total += m.totalFee();
        }
        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", total));
    }
}
