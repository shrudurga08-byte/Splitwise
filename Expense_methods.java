import java.util.Scanner;
public class Expense_methods {
    Scanner sc = new Scanner(System.in);
    // Create Expense
    public void Create_expense(String gname, String expname, int totamt,
                               User currentuser,
                               Group[] listofgroups,
                               Expense[] listofexpenses) {
        Group g = null;
        // Find Group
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
        // Check Expense Name
        for (int i = 0; i < listofexpenses.length; i++) {
            if (listofexpenses[i] != null &&
                    listofexpenses[i].group == g &&
                    listofexpenses[i].expname.equals(expname)) {
                System.out.println("Expense already exists.");
                return;
            }
        }
        Expense e = new Expense();
        e.expname = expname;
        e.owner = currentuser;
        e.group = g;
        e.totamt = totamt;
        e.rem_amt = totamt;
        int index = 0;
        int totalShare = 0;
        for (int i = 0; i < g.group_members.length; i++) {
            if (g.group_members[i] != null) {
                System.out.println("\nInclude "
                        + g.group_members[i].username
                        + " ?");
                System.out.println("1.Yes");
                System.out.println("2.No");
                int choice = sc.nextInt();
                if (choice == 1) {
                    Share s = new Share();
                    s.owner = g.group_members[i];
                    System.out.print("Contribution : ");
                    s.share = sc.nextInt();
                    s.settled_amt = 0;
                    s.rem_amt = s.share;
                    totalShare += s.share;
                    e.shares[index] = s;
                    index++;
                }
            }
        }
        if (totalShare != totamt) {
            System.out.println("Total Share should be "
                    + totamt);
            return;
        }
        for (int i = 0; i < listofexpenses.length; i++) {
            if (listofexpenses[i] == null) {
                listofexpenses[i] = e;
                System.out.println("Expense Created Successfully!");
                return;
            }
        }
        System.out.println("Expense List Full.");
    }
    // Settle Expense
    public void settle_expense(String expname,
                               String gname,
                               String uname,
                               Group[] listofgroups,
                               Expense[] listofexpenses) {
        Expense e = null;
        for (int i = 0; i < listofexpenses.length; i++) {
            if (listofexpenses[i] != null &&
                    listofexpenses[i].expname.equals(expname) &&
                    listofexpenses[i].group.groupname.equals(gname)) {
                e = listofexpenses[i];
                break;
            }
        }
        if (e == null) {
            System.out.println("Expense not found.");
            return;
        }
        Share sh = null;
        for (int i = 0; i < e.shares.length; i++) {
            if (e.shares[i] != null &&
                    e.shares[i].owner.username.equals(uname)) {
                sh = e.shares[i];
                break;
            }
        }
        if (sh == null) {
            System.out.println("Member not found.");
            return;
        }
        System.out.println("Contribution : "
                + sh.share);
        System.out.println("Already Paid : "
                + sh.settled_amt);
        System.out.print("Enter Amount : ");
        int amt = sc.nextInt();
        if (amt > sh.rem_amt) {
            System.out.println("Invalid Amount");
            return;
        }
        sh.settled_amt += amt;
        sh.rem_amt -= amt;
        e.settled_amt += amt;
        e.rem_amt -= amt;
        System.out.println("Expense Settled Successfully.");
        System.out.println("Remaining : "
                + sh.rem_amt);
    }
    // View Expense
    public void view_expense(String expname,
                             Expense[] listofexpenses) {
        Expense e = null;
        for (int i = 0; i < listofexpenses.length; i++) {
            if (listofexpenses[i] != null &&
                    listofexpenses[i].expname.equals(expname)) {
                e = listofexpenses[i];
                break;
            }
        }
        if (e == null) {
            System.out.println("Expense not found.");
            return;
        }
        System.out.println("\nExpense Name : "
                + e.expname);
        System.out.println("Group : "
                + e.group.groupname);
        System.out.println("Owner : "
                + e.owner.username);
        System.out.println("Total Amount : "
                + e.totamt);
        System.out.println("Settled : "
                + e.settled_amt);
        System.out.println("Remaining : "
                + e.rem_amt);
        System.out.println("\nMembers");
        for (int i = 0; i < e.shares.length; i++) {
            if (e.shares[i] != null) {
                Share s = e.shares[i];
                System.out.println("-----------------------");
                System.out.println("Member : "
                        + s.owner.username);
                System.out.println("Share : "
                        + s.share);
                System.out.println("Paid : "
                        + s.settled_amt);
                System.out.println("Remaining : "
                        + s.rem_amt);
            }
        }
    }
}