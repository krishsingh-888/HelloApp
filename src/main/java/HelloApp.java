public class HelloApp {
    public static void main(String[] args) {
        String name = "World"; // The default name
        
        if (args.length > 0) {
            name = args[0];    // Overwrite it if a name is provided
        }
        
        System.out.println("Hello, " + name + "!");
    }
}