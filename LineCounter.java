import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

// TMMC Assignment
public class LineCounter {

    // Threshold for detecting "black" (0-255)
    private static final int BLACK_THRESHOLD = 120;

    public static void main(String[] args) {
        // Requirement: Handle exactly 1 argument
        if (args.length != 1) {
            System.out.println("Error: Invalid number of arguments.");
            System.out.println("Usage: java LineCounter <absolute_path_to_image>");
            return;
        }

        
        try {
            String filePath = args[0]; // args will only have 1 argument. (If Invalid argument, Buffer File reader won't be able to read it)
            int lineCount = countVerticalLines(filePath);
            System.out.println(lineCount);
        
        } catch (IOException e) {
            System.out.println("Error: Could not read the file. " + e.getMessage());
            System.out.println("Usage: java LineCounter <absolute_path_to_image>");
        } catch (Exception e) {
            // Application must not crash
            // Any other unkonwn error
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    /**
     * This function reads the middle line of the image, and find black lines
     */
    private static int countVerticalLines(String path) throws IOException {
        File file = new File(path);
        //Check if file exists
        if (!file.exists()) {
            throw new IOException("The system cannot find the path specified.");
        }

        BufferedImage image = ImageIO.read(file);

        if (image == null) {
            throw new IOException("File is not a valid image or the format is unsupported.");
        }

        int width = image.getWidth();
        int height = image.getHeight();
        
        if (width == 0 || height == 0) {
            throw new IOException("Image dimensions are invalid (0x0).");
        }

        int scanY = height / 2; // Scan the middle row, because the line extents from top to bottom, so middle must be black. 
        
        int lineCount = 0;
        boolean insideLine = false;

        for (int x = 0; x < width; x++) {
            int rgb = image.getRGB(x, scanY);
            
            if (isBlack(rgb)) {
                if (!insideLine) {
                    // We just hit the start of a new black line
                    lineCount++;
                    insideLine = true;
                }
            } else {
                // We hit a white pixel, current line (if any) has ended
                insideLine = false;
            }
        }

        return lineCount;
    }

    /**
     * Determines if a pixel is "black" based on its RGB components.
     * Extracts Red, Green, and Blue and checks against threshold.
     */
    private static boolean isBlack(int rgb) {
        int r = (rgb >> 16) & 0xFF;  // masking around red pixel values
        int g = (rgb >> 8) & 0xFF; // masking around green pixel values
        int b = (rgb) & 0xFF; // masking around blue pixel values


        // Print Noisy Pixels
        // if (!((r == 0 || r == 255) && (g == 0 || g == 255) && (b == 0 || b == 255))) {
        //     System.out.println("Noisy Pixel Found -> R: " + r + " G: " + g + " B: " + b);
        // }


        // In a perfect world, black is 0,0,0. In current JPG, there are few pixels, which are not exactly black. 
        return (r < BLACK_THRESHOLD && g < BLACK_THRESHOLD && b < BLACK_THRESHOLD);
    }
}