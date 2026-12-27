
import java.util.Set;

public class Treasurer extends Member {

    public Treasurer(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getRole() {
        return "Treasurer";
    }

    @Override
    public void performDuties() {
        System.out.println("Managing club finances and maintaining expense records.");
    }

    @Override
    public Set<String> getPermissions() {
        return Set.of(
            "MANAGE_FUNDS",
            "VIEW_REPORTS",
            "RECORD_EXPENSES"
        );
    }
}