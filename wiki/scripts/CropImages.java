import java.awt.image.BufferedImage;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;

/**
 * Moves WikiPreviewsTest snapshots from a module's src/test/snapshots/images into the wiki,
 * named after the component (Name.png, Name-dark.png) and cropped to the non-background area.
 *
 * Usage: java CropImages.java <snapshots dir> <wiki images dir>
 */
public class CropImages {
    private static final Pattern SNAPSHOT = Pattern.compile("WikiPreviewsTest_render\\[(.+)]_wiki\\.png$");
    private static final int PADDING = 16;
    private static final int TOLERANCE = 12;

    public static void main(String[] args) throws Exception {
        File in = new File(args[0]);
        File out = new File(args[1]);
        out.mkdirs();
        File[] files = in.listFiles();
        if (files == null) return;
        for (File file : files) {
            Matcher m = SNAPSHOT.matcher(file.getName());
            if (!m.find()) continue;
            BufferedImage cropped = crop(ImageIO.read(file));
            ImageIO.write(cropped, "png", new File(out, m.group(1) + ".png"));
            if (!file.delete()) throw new IllegalStateException("Could not delete " + file);
            System.out.println(m.group(1));
        }
    }

    /** Crops to the area that differs from the bottom-right (background) pixel, plus padding. */
    private static BufferedImage crop(BufferedImage img) {
        int w = img.getWidth(), h = img.getHeight();
        int background = img.getRGB(w - 1, h - 1);
        int minX = w, minY = h, maxX = -1, maxY = -1;
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                if (difference(img.getRGB(x, y), background) > TOLERANCE) {
                    minX = Math.min(minX, x);
                    minY = Math.min(minY, y);
                    maxX = Math.max(maxX, x);
                    maxY = Math.max(maxY, y);
                }
            }
        }
        if (maxX < 0) return img;
        minX = Math.max(0, minX - PADDING);
        minY = Math.max(0, minY - PADDING);
        maxX = Math.min(w - 1, maxX + PADDING);
        maxY = Math.min(h - 1, maxY + PADDING);
        return img.getSubimage(minX, minY, maxX - minX + 1, maxY - minY + 1);
    }

    private static int difference(int a, int b) {
        int d = 0;
        for (int shift = 0; shift <= 16; shift += 8) {
            d = Math.max(d, Math.abs(((a >> shift) & 255) - ((b >> shift) & 255)));
        }
        return d;
    }
}
