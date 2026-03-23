class patterndemo {
    public static void main(String args[]) {

        // Check if argument is provided
        if (args.length == 0) {
            System.out.println("Please provide a number as argument");
            return;
        }

        int n = Integer.parseInt(args[0]);

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + "\t");
            }
            System.out.println();
        }
    }
}
