//Command line java 

public class CmdDemo {
    public static void main(String[] args) {
        // Check if any arguments are passed
        if (args.length == 0) {
            System.out.println("No command line arguments found!");
        } else {
            System.out.println("You passed these arguments:");
            for (String arg : args) {
                System.out.println(arg);
            }
        }
    }
}
