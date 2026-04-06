public class UC6_helloapp {
        public static void main(String[] args) {
public class UC6 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello");
            return;
        }

        String greeting = "Hello " + String.join(", ", args);
        System.out.println(greeting);
        StringBuilder greeting = new StringBuilder("Hello ");

        for (String arg : args) {
            greeting.append(arg).append(", ");
        }
        String finalGreeting = greeting.substring(0, greeting.length() - 2);

        System.out.println(finalGreeting);
    }
}