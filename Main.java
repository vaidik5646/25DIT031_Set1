package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] members = new Membership[4];
        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (int i = 0; i < members.length; i++) {
            System.out.println("Created: " + members[i].receipt());
        }

        try {
            Membership invalid = new BasicMembership("Tina", 0);
            System.out.println("Created: " + invalid.receipt());
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        String[] reqNames = {"Meera", "Meera", "Karan", "Asha"};
        int[] reqDays = {20, 15, 30, 10};

        for (int i = 0; i < reqNames.length; i++) {
            Membership target = null;
            for (int j = 0; j < members.length; j++) {
                if (members[j].getName().equals(reqNames[i])) {
                    target = members[j];
                    break;
                }
            }
            if (target != null) {
                if (target instanceof Freezable) {
                    Freezable f = (Freezable) target;
                    try {
                        f.freeze(reqDays[i]);
                        System.out.println(target.getName() + ": frozen " + reqDays[i] + " day(s)");
                    } catch (FreezeLimitException e) {
                        System.out.println(target.getName() + ": " + e.getMessage());
                    }
                } else {
                    System.out.println(target.getName() + ": freezing not available for " + target.type());
                }
            }
        }

        double totalFees = 0;
        for (int i = 0; i < members.length; i++) {
            totalFees = totalFees + members[i].totalFee();
        }

        System.out.println("memberships created: " + Membership.getCreated());
        System.out.println("total fees: Rs. " + String.format("%.2f", totalFees));
    }
}

