public class Main {
    public static void main(String[] args) {
        Gym gym = new Gym("Fitness Club", 5);

        GymMember m1 = new GymMember("Alex", 20, 15000);
        GymMember m2 = new GymMember("John", 22, 18000, true, 6);

        gym.addMember(m1);
        gym.addMember(m2);

        System.out.println("=== All Members ===");
        gym.printAll();

        System.out.println("\n=== Search Member ===");

        GymMember found = gym.findMemberById(2);

        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Member not found");
        }

        System.out.println("\n=== Active Members ===");

        System.out.println("Active members: " + gym.getActiveMembersCount());

        m1.cancelMembership();

        System.out.println("Active members: " + gym.getActiveMembersCount());

        m1.activateMembership();

        System.out.println("\n=== Visits ===");

        m1.visitGym();
        m1.visitGym();
        m1.visitGym();

        m2.visitGym();
        m2.visitGym();

        System.out.println("Total visits: " + gym.getTotalVisits());

        System.out.println("\n=== Discount ===");

        System.out.println("Old cost: " + m1.getCost());

        m1.applyDiscount(50);

        System.out.println("New cost: " + m1.getCost());

        System.out.println("\n=== After Removal ===");

        gym.removeMember(2);
        gym.printAll();


        System.out.println("\n=== Exception Handling ===");

        try {
            m1.setAge(-20);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}