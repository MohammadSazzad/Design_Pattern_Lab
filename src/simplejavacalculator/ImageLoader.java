package simplejavacalculator;

import java.io.IOException;
import java.io.InputStream;
import java.awt.Image;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

/**
 * Small image loader utility (Factory-like static method).
 * Replaces the ad-hoc BufferedImageCustom instance-based loader.
 */
public final class ImageLoader {
    private ImageLoader() {}

    public static Image load(String resourcePath) throws IOException {
        if (resourcePath == null) throw new IllegalArgumentException("resourcePath is null");
        try (InputStream is = ImageLoader.class.getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new IOException("Resource not found: " + resourcePath);
            }
            BufferedImage img = ImageIO.read(is);
            if (img == null) {
                throw new IOException("Failed to read image from: " + resourcePath);
            }
            return img;
        }
    }
}
