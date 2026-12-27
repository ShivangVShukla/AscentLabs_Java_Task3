import java.util.Set;

public class Volunteer extends Member {

    public Volunteer(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getRole() {
        return "Volunteer";
    }

    @Override
    public void performDuties() {
        System.out.println("Assisting with event arrangements and club activities.");
    }

    @Override
    public Set<String> getPermissions() {
        return Set.of(
            "ASSIST_EVENTS",
            "VIEW_EVENTS"
        );
    }
}