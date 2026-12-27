import java.util.Set;

public abstract class Member {

    private int id;
    private String name;
    private String email;

    public Member(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public abstract String getRole();

    public abstract void performDuties();

    public abstract Set<String> getPermissions();

    public boolean hasPermission(String permission) {
        return getPermissions().contains(permission);
    }
}