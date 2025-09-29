public class Anonymous {
    public static void main(String[] args) {
        // Creating an anonymous class that extends Thread
        Thread thread = new Thread() {
            @Override
            public void run() {
                System.out.println("Hello from the anonymous thread!");
            }
        };

        // Starting the thread
        thread.start();
    }
    
}
