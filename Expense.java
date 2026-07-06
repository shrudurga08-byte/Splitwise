public class Expense {
    String expname;
    User owner;
    int totamt;
    Group group;
    int settled_amt;
    int rem_amt;
    Share[] shares;
    Expense() {
        shares = new Share[10];
    }
}