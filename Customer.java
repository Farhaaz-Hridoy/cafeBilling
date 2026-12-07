public class Customer {
    private String name;
    private boolean isStudent;

    public Customer(String name, boolean isStudent) {
        this.name = name;
        this.isStudent = isStudent;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public boolean isStudent() { return isStudent; }
    public void setStudent(boolean student) { isStudent = student; }
}