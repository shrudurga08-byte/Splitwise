import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User current_user = null;
        User[] listofusers = new User[10];
        Group[] listofgroups = new Group[10];
        Expense[] listofexpenses = new Expense[10];
        User_method user = new User_method();
        Group_methods group = new Group_methods();
        Expense_methods expense = new Expense_methods();
        while (true) {
            System.out.println("\n========== SPLITWISE ==========");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Delete Account");
            System.out.println("4. Exit");
            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Username : ");
                    String username = sc.nextLine();
                    System.out.print("Enter Password : ");
                    String password = sc.nextLine();
                    user.create_account(username, password, listofusers);
                    break;
                case 2:
                    System.out.print("Enter Username : ");
                    username = sc.nextLine();
                    System.out.print("Enter Password : ");
                    password = sc.nextLine();
                    current_user = user.login(username, password, listofusers);
                    if (current_user == null) {
                        break;
                    }
                    boolean logout = false;
                    while (!logout) {
                        System.out.println("\n========== MENU ==========");
                        System.out.println("1. Group");
                        System.out.println("2. Expense");
                        System.out.println("3. Logout");
                        System.out.print("Enter Choice : ");
                        int option = sc.nextInt();
                        sc.nextLine();
                        switch (option) {
                            case 1:
                                System.out.println("\n------ GROUP ------");
                                System.out.println("1. Create Group");
                                System.out.println("2. Add Member");
                                System.out.println("3. Remove Member");
                                System.out.println("4. Rename Group");
                                System.out.println("5. Delete Group");
                                System.out.println("6. Display Groups");
                                System.out.print("Enter Choice : ");
                                int gchoice = sc.nextInt();
                                sc.nextLine();
                                switch (gchoice) {
                                    case 1:
                                        System.out.print("Enter Group Name : ");
                                        String gname = sc.nextLine();
                                        group.create_groups(gname,
                                                current_user,
                                                listofgroups);
                                        break;
                                    case 2:
                                        System.out.print("Enter Group Name : ");
                                        gname = sc.nextLine();
                                        group.add_members(gname,
                                                listofgroups,
                                                listofusers,
                                                current_user);
                                        break;
                                    case 3:
                                        System.out.print("Enter Group Name : ");
                                        gname = sc.nextLine();
                                        System.out.print("Enter Username : ");
                                        String uname = sc.nextLine();
                                        group.remove_members(gname,
                                                uname,
                                                listofgroups,
                                                current_user);
                                        break;
                                    case 4:
                                        System.out.print("Enter Old Group Name : ");
                                        String oldname = sc.nextLine();
                                        System.out.print("Enter New Group Name : ");
                                        String newname = sc.nextLine();
                                        group.rename_groupname(oldname,
                                                newname,
                                                listofgroups,
                                                current_user);
                                        break;
                                    case 5:
                                        System.out.print("Enter Group Name : ");
                                        gname = sc.nextLine();
                                        group.delete_group(gname,
                                                listofgroups,
                                                current_user);
                                        break;
                                    case 6:
                                        group.display_group_details(listofgroups);
                                        break;
                                    default:
                                        System.out.println("Invalid Choice");
                                }
                                break;
                            case 2:
                                System.out.println("\n------ EXPENSE ------");
                                System.out.println("1. Create Expense");
                                System.out.println("2. Settle Expense");
                                System.out.println("3. View Expense");
                                System.out.print("Enter Choice : ");
                                int echoice = sc.nextInt();
                                sc.nextLine();
                                switch (echoice) {
                                    case 1:
                                        System.out.print("Enter Group Name : ");
                                        String gname = sc.nextLine();
                                        System.out.print("Enter Expense Name : ");
                                        String expname = sc.nextLine();
                                        System.out.print("Enter Total Amount : ");
                                        int amount = sc.nextInt();
                                        sc.nextLine();
                                        expense.Create_expense(
                                                gname,
                                                expname,
                                                amount,
                                                current_user,
                                                listofgroups,
                                                listofexpenses);
                                        break;
                                    case 2:
                                        System.out.print("Enter Group Name : ");
                                        gname = sc.nextLine();
                                        System.out.print("Enter Expense Name : ");
                                        expname = sc.nextLine();
                                        System.out.print("Enter Username : ");
                                        String uname = sc.nextLine();
                                        expense.settle_expense(
                                                expname,
                                                gname,
                                                uname,
                                                listofgroups,
                                                listofexpenses);
                                        break;
                                    case 3:
                                        System.out.print("Enter Expense Name : ");
                                        expname = sc.nextLine();
                                        expense.view_expense(
                                                expname,
                                                listofexpenses);
                                        break;
                                    default:
                                        System.out.println("Invalid Choice");
                                }
                                break;
                            case 3:
                                logout = true;
                                current_user = null;
                                System.out.println("Logged Out Successfully.");
                                break;
                            default:
                                System.out.println("Invalid Choice");
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter Username : ");
                    String uname = sc.nextLine();
                    System.out.print("Enter Password : ");
                    String pass = sc.nextLine();
                    user.delete_account(uname,
                            pass,
                            listofusers);
                    break;
                case 4:
                    System.out.println("Thank You for Using Splitwise!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}