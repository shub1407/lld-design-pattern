package structural.proxy.naive;


import structural.proxy.HighResolutionImage;

public class ImageGalleryAppV1 {
    public static void main(String[] args) {
        System.out.println("Application Started. Initializing images for gallery...");

        structural.proxy.Image image1 = new HighResolutionImage("photo1.jpg");
        structural.proxy.Image image2 = new HighResolutionImage("photo2.png");
        structural.proxy.Image image3 = new HighResolutionImage("photo3.gif");

        System.out.println("\nGallery initialized. User might view an image now.");

        System.out.println("User requests to display " + image1.getFileName());
        image1.display();

        System.out.println("\nUser requests to display " + image3.getFileName());
        image3.display();

        System.out.println("\nApplication finished.");
    }
}
