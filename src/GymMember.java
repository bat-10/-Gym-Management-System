public class GymMember {
    private static int nextId = 1 ;
    private final int id ;
    private String name ;
    private int age ;
    private double cost ;
    private boolean active ;
    private int visits;

    public GymMember(String name , int age , double cost , boolean active , int visits){
        setName(name);
        setAge(age);
        setCost(cost);
        setActive(active);
        setVisits(visits);
        this.id = nextId++;
    }
    public GymMember(String name , int age , double cost){
        this(name,age,cost,true,0);
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name ;
    }
    public int getAge(){
        return age ;
    }
    public double getCost(){
        return cost ;
    }
    public boolean getActive(){
        return active ;
    }
    public int getVisits(){
        return visits;
    }
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        } else {
            this.name = name;
        }
    }
    public void setActive(boolean active) {
        this.active = active;
    }
    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Invalid age");
        }
    }
    public void setCost(double cost) {
        if (cost >= 0 && Double.isFinite(cost)) {
            this.cost = cost;
        } else {
            throw new IllegalArgumentException("Invalid cost");
        }
    }

    public void setVisits(int visits) {
        if (visits >= 0) {
            this.visits = visits;
        } else {
            throw new IllegalArgumentException("Invalid visits");
        }
    }
    public void visitGym() {
        if (active == true) {
            visits++;
        } else {
            throw new IllegalStateException("Membership is inactive");
        }
    }
    public void activateMembership(){
        this.active = true ;

    }
    public void cancelMembership(){
        this.active = false ;
    }
    public void applyDiscount(double percent) {
        if (percent > 0 && percent <= 100) {
            cost = cost - cost * percent / 100;
        } else {
            throw new IllegalArgumentException("Invalid discount");
        }
    }
    @Override
    public String toString(){
        return "ID: " + id + " Name: " + name + " Age: " + age + " Cost: " + cost + " Active: " + active + " Visits: " + visits ;
    }
}
