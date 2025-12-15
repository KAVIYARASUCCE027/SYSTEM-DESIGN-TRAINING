public class Logger {

    private static Logger logger;                  // static is used to make the object avai to main function, without static the main cannot access the object,we need to create a new-> it violates the singleton principle
    private Logger() {
        System.out.println("Logger created");
    }

    public static Logger getInstance() {
        if (logger == null) {   
            logger = new Logger();
        }
        return logger;          
    }

    public void log(String message) {
        System.out.println("LOG: " + message);
    }
}
