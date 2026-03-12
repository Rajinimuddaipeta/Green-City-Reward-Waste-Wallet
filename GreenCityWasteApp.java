import java.util.*;

// CO2: Abstract Data Types using classes
class User {
    String name;
    String password;
    int wallet = 0;
    int earned = 0;
    int used = 0;

    // CO3: Queue used for activity history
    Queue<String> history = new LinkedList<>();

    User(String name, String password) {
        this.name = name;
        this.password = password;
    }
}

public class GreenCityWasteApp {

    static Scanner sc = new Scanner(System.in);

    // CO4: HashMap used for fast lookup of users
    static HashMap<String, User> users = new HashMap<>();

    static User currentUser = null;

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n=== GREEN CITY WASTE REWARDS ===");
            System.out.println("1 Register");
            System.out.println("2 Login");
            System.out.println("3 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.exit(0);
            }
        }
    }

    // CO2: Insert operation in ADT
    static void register() {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (users.containsKey(name)) {
            System.out.println("User already exists!");
            return;
        }

        users.put(name, new User(name, pass));
        System.out.println("Account Created!");
    }

    // CO4: HashMap search operation
    static void login() {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (users.containsKey(name) && users.get(name).password.equals(pass)) {
            currentUser = users.get(name);
            dashboard();
        } else {
            System.out.println("Invalid login!");
        }
    }

    static void dashboard() {

        while (true) {

            System.out.println("\n=== DASHBOARD ===");
            System.out.println("Wallet Balance: ₹" + currentUser.wallet);

            System.out.println("1 Dispose Waste");
            System.out.println("2 Food Order");
            System.out.println("3 Donate");
            System.out.println("4 Pay Shop");
            System.out.println("5 View History");
            System.out.println("6 Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    disposeWaste();
                    break;
                case 2:
                    foodOrder();
                    break;
                case 3:
                    donate();
                    break;
                case 4:
                    payment();
                    break;
                case 5:
                    showHistory();
                    break;
                case 6:
                    return;
            }
        }
    }

    // CO1: Algorithm logic for reward calculation
    static void disposeWaste() {

        System.out.println("Waste Types:");
        System.out.println("1 Plastic (₹2)");
        System.out.println("2 Wet Waste (₹1)");
        System.out.println("3 Dry Waste (₹1)");
        System.out.println("4 Glass (₹1)");

        int type = sc.nextInt();

        int reward = (type == 1) ? 2 : 1;

        currentUser.wallet += reward;
        currentUser.earned += reward;

        currentUser.history.add("Waste disposed reward +₹" + reward);

        System.out.println("Reward added!");
    }

    // CO5: Practical application of linear data structures
    static void foodOrder() {

        String[] food = {"Pizza", "Burger", "Biryani", "Noodles"};
        int[] price = {200, 120, 250, 150};

        System.out.println("Food Menu:");

        for (int i = 0; i < food.length; i++) {
            System.out.println((i + 1) + " " + food[i] + " ₹" + price[i]);
        }

        int choice = sc.nextInt();

        int cost = price[choice - 1];

        if (currentUser.wallet < cost) {
            System.out.println("Not enough balance!");
            return;
        }

        currentUser.wallet -= cost;
        currentUser.used += cost;

        currentUser.history.add("Food ordered: " + food[choice - 1]);

        System.out.println("Order successful!");
    }

    static void donate() {

        System.out.print("Enter donation amount: ");
        int amt = sc.nextInt();

        if (currentUser.wallet < amt) {
            System.out.println("Insufficient balance!");
            return;
        }

        currentUser.wallet -= amt;
        currentUser.used += amt;

        currentUser.history.add("Donated ₹" + amt);

        System.out.println("Donation successful!");
    }

    static void payment() {

        System.out.print("Enter shop payment amount: ");
        int amt = sc.nextInt();

        if (currentUser.wallet < amt) {
            System.out.println("Insufficient balance!");
            return;
        }

        currentUser.wallet -= amt;
        currentUser.used += amt;

        currentUser.history.add("Shop payment ₹" + amt);

        System.out.println("Payment done!");
    }

    // CO3: Queue traversal
    static void showHistory() {

        System.out.println("\n=== Activity History ===");

        for (String h : currentUser.history) {
            System.out.println(h);
        }
    }
}