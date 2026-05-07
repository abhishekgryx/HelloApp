public class HelloApp {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        StringBuilder names = new StringBuilder();
        int idx = 0;
        for (String name : args) {
            names.append(name);
            if (idx < args.length - 1) {
                names.append(", ");
            }
            idx++;
        }
        System.out.println("Hello, " + names + "!");
    }
}
