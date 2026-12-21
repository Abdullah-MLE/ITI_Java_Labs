class Task1 {

    public static void main(String args[]) {

        if (args.length == 0) {
            System.out.println("Params must be more than 0");
            return;
        }

        if (args.length > 2) {
            System.out.println("Params must be less than or equal to 2");
            return;
        }

        if (args.length < 2) {
            System.out.println("You must provide 2 parameters");
            return;
        }

        try {
            int n = Integer.parseInt(args[0]);

            for (int i = 0; i < n; i++) {
                System.out.println(args[1]);
            }
        }
        catch (NumberFormatException error) {
            System.out.println("Must be an integer");
        }
    }
}
