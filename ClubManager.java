import java.util.ArrayList;
import java.util.List;

public class ClubManager {

    private List<Member> members;

    public ClubManager() {
        members = new ArrayList<>();
    }

    public void addMember(Member member) {

        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId() == member.getId()) {
                System.out.println("Member ID already exists!");
                return;
            }
        }

        members.add(member);
        System.out.println(member.getName() + " added successfully.");
    }

    public void removeMember(int id) {

        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId() == id) {
                System.out.println(
                    members.get(i).getName() + " removed successfully."
                );

                members.remove(i);
                return;
            }
        }

        System.out.println("Member not found!");
    }

    public void displayMembers() {

        System.out.println("\n========== CLUB MEMBERS ==========");

        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }

        for (int i = 0; i < members.size(); i++) {

            Member member = members.get(i);

            System.out.println("\nID       : " + member.getId());
            System.out.println("Name     : " + member.getName());
            System.out.println("Email    : " + member.getEmail());
            System.out.println("Role     : " + member.getRole());

            System.out.print("Duties   : ");
            member.performDuties();

            System.out.println("Permissions: " + member.getPermissions());
        }

        System.out.println("\nTotal Members: " + members.size());
        System.out.println("==================================");
    }

    public void checkPermission(int id, String permission) {

        for (int i = 0; i < members.size(); i++) {

            Member member = members.get(i);

            if (member.getId() == id) {

                if (member.hasPermission(permission)) {
                    System.out.println(
                        member.getName() + " is authorized to perform "
                        + permission + "."
                    );
                } else {
                    System.out.println(
                        member.getName() + " is NOT authorized to perform "
                        + permission + "."
                    );
                }

                return;
            }
        }

        System.out.println("Member not found!");
    }
}