public class UC4_helloapp {
    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println("Hello, " + String.join(" ", args) + "!");
            System.out.print("Hello");
            for (String arg : args) {
                System.out.print(" " + arg);
            }
            System.out.println();
        } else {
            System.out.println("Hello, Guest!");
        }
    }
}
}