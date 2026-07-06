import java.util.Scanner;
public class Group_methods {
    // Create Group
    public void create_groups(String gname,
                              User currentuser,
                              Group[] listofgroups) {
        for (int i = 0; i < listofgroups.length; i++) {
            if (listofgroups[i] != null &&
                    listofgroups[i].groupname.equals(gname)) {
                System.out.println("Group already exists.");
                return;
            }
        }
        Group g = new Group(gname, currentuser);
        for (int i = 0; i < listofgroups.length; i++) {
            if (listofgroups[i] == null) {
                listofgroups[i] = g;
                System.out.println("Group Created Successfully!");
                return;
            }
        }
        System.out.println("No space for creating group.");
    }
    // Add Member
    public void add_members(String gname,
                            Group[] listofgroups,
                            User[] listofusers,
                            User currentuser) {
        Scanner sc = new Scanner(System.in);
        Group g = null;
        for (int i = 0; i < listofgroups.length; i++) {
            if (listofgroups[i] != null &&
                    listofgroups[i].groupname.equals(gname)) {
                g = listofgroups[i];
                break;
            }
        }
        if (g == null) {
            System.out.println("Group not found.");
            return;
        }
        if (g.admin != currentuser) {
            System.out.println("Only Admin can add members.");
            return;
        }
        System.out.print("Enter username : ");
        String uname = sc.nextLine();
        User found = null;
        for (int i = 0; i < listofusers.length; i++) {
            if (listofusers[i] != null &&
                    listofusers[i].username.equals(uname)) {
                found = listofusers[i];
                break;
            }
        }
        if (found == null) {
            System.out.println("User not found.");
            return;
        }
        for (int i = 0; i < g.group_members.length; i++) {
            if (g.group_members[i] == found) {
                System.out.println("Member already exists.");
                return;
            }
        }
        for (int i = 0; i < g.group_members.length; i++) {
            if (g.group_members[i] == null) {
                g.group_members[i] = found;
                System.out.println("Member Added Successfully!");
                return;
            }
        }
        System.out.println("Group is Full.");
    }
    // Remove Member
    public void remove_members(String gname,
                               String uname,
                               Group[] listofgroups,
                               User currentuser) {
        Group g = null;
        for (int i = 0; i < listofgroups.length; i++) {
            if (listofgroups[i] != null &&
                    listofgroups[i].groupname.equals(gname)) {
                g = listofgroups[i];
                break;
            }
        }
        if (g == null) {
            System.out.println("Group not found.");
            return;
        }
        if (g.admin != currentuser) {
            System.out.println("Only Admin can remove members.");
            return;
        }
        for (int i = 0; i < g.group_members.length; i++) {
            if (g.group_members[i] != null &&
                    g.group_members[i].username.equals(uname)) {
                g.group_members[i] = null;
                System.out.println("Member Removed Successfully!");
                return;
            }
        }
        System.out.println("Member not found.");
    }
    // Rename Group
    public void rename_groupname(String oldname,
                                 String newname,
                                 Group[] listofgroups,
                                 User currentuser) {
        for (int i = 0; i < listofgroups.length; i++) {
            if (listofgroups[i] != null &&
                    listofgroups[i].groupname.equals(oldname)) {
                if (listofgroups[i].admin != currentuser) {
                    System.out.println("Only Admin can rename.");
                    return;
                }
                listofgroups[i].groupname = newname;
                System.out.println("Group Renamed Successfully!");
                return;
            }
        }
        System.out.println("Group not found.");
    }
    // Delete Group
    public void delete_group(String gname,
                             Group[] listofgroups,
                             User currentuser) {
        for (int i = 0; i < listofgroups.length; i++) {
            if (listofgroups[i] != null &&
                    listofgroups[i].groupname.equals(gname)) {
                if (listofgroups[i].admin != currentuser) {
                    System.out.println("Only Admin can delete.");
                    return;
                }
                listofgroups[i] = null;
                System.out.println("Group Deleted Successfully!");
                return;
            }
        }
        System.out.println("Group not found.");
    }
    // Display Groups
    public void display_group_details(Group[] listofgroups) {
        System.out.println("\n------ GROUP DETAILS ------");
        for (int i = 0; i < listofgroups.length; i++) {
            if (listofgroups[i] != null) {
                System.out.println("Group : "
                        + listofgroups[i].groupname);
                System.out.println("Admin : "
                        + listofgroups[i].admin.username);
                System.out.println("Members : ");
                for (int j = 0;
                     j < listofgroups[i].group_members.length;
                     j++) {
                    if (listofgroups[i].group_members[j] != null) {

                        System.out.println("- "
                                + listofgroups[i]
                                .group_members[j].username);
                    }
                }
                System.out.println();
            }
        }
    }
}