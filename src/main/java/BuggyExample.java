public class BuggyExample {

    public static void main(String[] args) {

        String name = null;

        System.out.println(name.length());

        int x = 10;

        if (x == 10) {
            System.out.println("Value is 10");
        }

        int unusedVariable = 100;
    }
}
