public class Task2 {
    public static void repeatString(String args[]) {
        if (args.length != 2) {
            System.out.println("Enter Only two values");
            return;
        }
        int count = Integer.parseInt(args[0]);
        if (count < 0) {
            System.out.println("Number must be 0 or greater.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(args[1]);
        }
    }

    public static void main(String args[]) {
        repeatString(args);
    }
}