package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = {
                new BasicMembership("Asha", 3),
                new BasicMembership("Ravi"),
                new PremiumMembership("Meera", 6),
                new PremiumMembership("Karan", 12),
        };

        for (Membership membership : memberships) {
            System.out.println("Created: " + membership.receipt());
        }

        try {
            Membership rejected = new BasicMembership("Tina", 0);
            System.out.println("Unexpected: " + rejected.receipt());
        } catch (InvalidDurationException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }

        processFreeze(memberships[2], 20);
        processFreeze(memberships[2], 15);
        processFreeze(memberships[3], 30);
        processFreeze(memberships[0], 10);

        double total = 0.0;
        for (Membership membership : memberships) {
            total += membership.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf("Total: Rs. %.2f%n", total);
    }

    private static void processFreeze(Membership membership, int days) {
        if (membership == null) {
            System.out.println("Membership: freezing not available");
        } else if (membership instanceof Freezable freezable) {
            try {
                freezable.freeze(days);
                System.out.println(
                        membership.getName() + ": frozen " + days + " day(s).");
            } catch (FreezeLimitException exception) {
                System.out.println(
                        membership.getName() + ": " + exception.getMessage());
            }
        } else {
            System.out.println(
                    membership.getName() + ": freezing not available for "
                            + membership.type());
        }
    }
}
