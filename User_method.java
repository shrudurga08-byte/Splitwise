public class User_method {
    // Create Account
    public void create_account(String un, String pass, User[] listofusers) {
        for (int i = 0; i < listofusers.length; i++) {
            if (listofusers[i] != null &&
                    listofusers[i].username.equals(un)) {
                System.out.println("Username already exists!");
                return;
            }
        }
        User u = new User(un, pass);
        for (int i = 0; i < listofusers.length; i++) {
            if (listofusers[i] == null) {
                listofusers[i] = u;
                System.out.println("Account Created Successfully!");
                return;
            }
        }
        System.out.println("No space for new users.");
    }
    // Login
    public User login(String un, String pass, User[] listofusers) {
        for (int i = 0; i < listofusers.length; i++) {
            if (listofusers[i] != null &&
                    listofusers[i].username.equals(un) &&
                    listofusers[i].password.equals(pass)) {
                System.out.println("Login Successful!");
                return listofusers[i];
            }
        }
        System.out.println("Invalid Username or Password");
        return null;
    }
    // Delete Account
    public void delete_account(String uname, String pass,
                               User[] listofusers) {
        for (int i = 0; i < listofusers.length; i++) {
            if (listofusers[i] != null &&
                    listofusers[i].username.equals(uname) &&
                    listofusers[i].password.equals(pass)) {
                listofusers[i] = null;
                System.out.println("Account Deleted Successfully!");
                return;
            }
        }
        System.out.println("Account not found.");
    }
}