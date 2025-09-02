import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class ImageResize {
    public static void main(String[] args) {
        try {
            String inputPath = args[0];    // input image path
            String outputPath = args[1];   // output image path
            int newWidth = Integer.parseInt(args[2]);   // new width
            int newHeight = Integer.parseInt(args[3]);  // new height

            BufferedImage originalImage = ImageIO.read(new File(inputPath));

            BufferedImage resizedImage = new BufferedImage(newWidth, newHeight, originalImage.getType());
            Graphics2D g = resizedImage.createGraphics();
            g.drawImage(originalImage, 0, 0, newWidth, newHeight, null);
            g.dispose();

            ImageIO.write(resizedImage, "jpg", new File(outputPath));

            System.out.println("Resized image saved at: " + outputPath);
            System.out.println("New Dimensions: " + newWidth + "x" + newHeight);

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
