public class Main {

    public static void main(String[] args) {

        ClubManager manager = new ClubManager();

        Member president = new President(
            101, "Shivang Shukla", "shivang@gmail.com"
        );

        Member treasurer = new Treasurer(
            102, "Rahul Sharma", "rahul@gmail.com"
        );

        Member volunteer1 = new Volunteer(
            103, "Aarav Patel", "aarav@gmail.com"
        );

        Member volunteer2 = new Volunteer(
            104, "Priya Singh", "priya@gmail.com"
        );

        System.out.println("ADDING CLUB MEMBERS");

        manager.addMember(president);
        manager.addMember(treasurer);
        manager.addMember(volunteer1);
        manager.addMember(volunteer2);

        manager.displayMembers();

        System.out.println("\n========== PERMISSION CHECKS ==========");

        manager.checkPermission(101, "APPROVE_BUDGET");
        manager.checkPermission(102, "MANAGE_FUNDS");
        manager.checkPermission(103, "APPROVE_BUDGET");

        System.out.println("\n========== REMOVE MEMBER ==========");

        manager.removeMember(104);

        manager.displayMembers();

        System.out.println("\n========== ADD NEW MEMBER ==========");

        Member volunteer3 = new Volunteer(
            105, "Neha Verma", "neha@gmail.com"
        );

        manager.addMember(volunteer3);

        manager.displayMembers();
    }
}