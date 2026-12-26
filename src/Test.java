public class Test {

    public static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println(testName + ": PASS");
        } else {
            System.out.println(testName + ": FAIL");
        }
    }

    public static void main(String[] args) {

        Gym gym = new Gym("Fitness Club", 5);

        GymMember m1 = new GymMember("Alex", 20, 15000);
        GymMember m2 = new GymMember("John", 22, 18000);

        // 1
        check("Constructor", m1.getAge() == 20);

        // 2
        check("Unique ID", m1.getId() != m2.getId());

        // 3
        m1.visitGym();
        check("Visit gym", m1.getVisits() == 1);

        // 4
        m1.applyDiscount(20);
        check("Discount", m1.getCost() == 12000);

        // 5
        gym.addMember(m1);
        check("Add member", gym.findMemberById(m1.getId()) == m1);

        // 6
        gym.addMember(m2);
        check("Active members", gym.getActiveMembersCount() == 2);

        // 7
        m2.visitGym();
        check("Total visits", gym.getTotalVisits() == 2);

        // 8
        gym.removeMember(m1.getId());
        check("Remove member", gym.findMemberById(m1.getId()) == null);

        // 9
        try {
            m1.setAge(-10);
            check("Invalid age", false);
        } catch (IllegalArgumentException e) {
            check("Invalid age", true);
        }

        // 10
        m2.cancelMembership();

        try {
            m2.visitGym();
            check("Inactive membership", false);
        } catch (IllegalStateException e) {
            check("Inactive membership", true);
        }
        // 11
        m1.setCost(0);
        check("Minimum cost", m1.getCost() == 0);
    }
}
