package behavorial.observer;

public class Main {
    public static void main(String[] args) {
        YoutubeChannel codersphile=new YoutubeChannel("CodersPhile");
        Subscriber shubham=new Subscriber("Shubham");
        Subscriber rahul=new Subscriber("Rahul");

        codersphile.add(shubham);
        codersphile.add(rahul);

        codersphile.uploadVideo("Spring Bean Scope & Lifecycle");

        // Now only rahul will not get the updates
        codersphile.remove(rahul);
        codersphile.uploadVideo("Abstraction & Interface");
    }
}