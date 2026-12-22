
public class Subscription {
    String name, plan;
    int days;
    double amount;

    Subscription(String n, int d, String p) {
        name = n;
        days = d;
        plan = p;

        if (plan.equals("Basic"))
            amount = days * 80;
        else
            amount = days * 120;
    }

    void display() {
        System.out.println(name + " : " + amount);
    }
}

class SubscriptionMain {
    public static void main(String[] args) {
        Subscription s1 = new Subscription("Vijay", 7, "Basic");
        Subscription s2 = new Subscription("Arvind", 10, "Basic");
        Subscription s3 = new Subscription("Ajith", 20, "Premium");

        s1.display();
        s2.display();
        s3.display();

        System.out.println("Highest Payer: " + s3.name);
    }
}
