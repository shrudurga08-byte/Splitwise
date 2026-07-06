public class Group {
    String groupname;
    User admin;
    User[] group_members;
    Group(String groupname, User currentuser) {
        this.groupname = groupname;
        this.admin = currentuser;
        group_members = new User[10];
        group_members[0] = currentuser;
    }
}