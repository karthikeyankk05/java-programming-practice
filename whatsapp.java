abstract class w1 {

    void chat(String name) {
        System.out.println("Chat with " + name);
    }

    void call(String name) {
        System.out.println("Calling " + name);
    }

    abstract void status(int seconds);
}

class w2 extends w1 {

    void payment(int amount) {
        System.out.println("Payment: Rs " + amount);
    }

    void status(int seconds) {
        System.out.println("Status duration: " + seconds + " seconds");
    }
}
class whatsapp {
    public static void main(String[] args) {
        w2 obj = new w2();

        obj.chat("Karthikeyan");
        obj.call("Friend");
        obj.payment(500);
        obj.status(15);
    }
}