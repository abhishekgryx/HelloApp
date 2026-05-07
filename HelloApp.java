public class HelloApp {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        String built = "";
        for (String name : args) {
            built = built + name + ", ";
        }
        String names = built.substring(0, built.length() - 2);
        System.out.println("Hello, " + names + "!");
    }
}
