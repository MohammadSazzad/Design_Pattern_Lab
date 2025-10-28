package simplejavacalculator;

import java.io.IOException;
import java.awt.Image;

/**
 * Deprecated compatibility wrapper. Use {@link ImageLoader} instead.
 */
@Deprecated
public class BufferedImageCustom {
    public Image imageReturn() throws IOException {
        return ImageLoader.load("/resources/icon/icon.png");
    }
}
