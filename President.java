import java.util.Set;

public class President extends Member {

    public President(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getRole() {
        return "President";
    }

    @Override
    public void performDuties() {
        System.out.println("Managing the club and coordinating all activities.");
    }

    @Override
    public Set<String> getPermissions() {
        return Set.of(
            "MANAGE_MEMBERS",
            "APPROVE_BUDGET",
            "ORGANIZE_EVENTS",
            "VIEW_REPORTS"
        );
    }
}