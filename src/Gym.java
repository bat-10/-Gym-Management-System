public class Gym {
    private String name;
    private GymMember[] members;
    private int size;

    public Gym(String name, int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        this.name = name;
        members = new GymMember[capacity];
        size = 0;
    }
    public void addMember(GymMember member){
        if(size < members.length){
            members[size] = member;
            size ++ ;
        } else {
            System.out.println("Gym is full");
        }

    }
    public String getName() {
        return name;
    }
    public GymMember findMemberById(int id) {
        for (int i = 0; i < size; i++) {
            if (id == members[i].getId()) {
                return members[i];
            }
        }
        return null;
    }
    public void removeMember(int id) {
        for (int i = 0; i < size; i++) {
            if (members[i].getId() == id) {

                for (int j = i; j < size - 1; j++) {
                    members[j] = members[j + 1];
                }

                size--;
                members[size] = null;
                return;
            }
        }
        System.out.println("Member not found");
    }
    public int getActiveMembersCount() {
        int count = 0;

        for (int i = 0; i < size; i++) {
            if (members[i].getActive() == true) {
                count++;
            }
        }

        return count;
    }
    public int getTotalVisits() {
        int totalVisits = 0;

        for (int i = 0; i < size; i++) {
            totalVisits += members[i].getVisits();
        }

        return totalVisits;
    }
    public void printAll() {
        if(size == 0){
            System.out.println("no members");
        }
        else{
            for(int i = 0 ; i < size ; i++){
                System.out.println(members[i]);
            }
        }
    }
}