/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.geometry.world;

import insane.jiraffe.helpers.Console;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import static java.lang.Math.pow;
import java.util.Random;
import javax.imageio.ImageIO;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public final class TerrainGenerator {
    
    int size;
    float[] heightmap;
    
    public void createMap(int s,float smooth)
    {
        size = s;
        heightmap = DiamondSquare.generate(size, smooth);
    }
    
    public float[] getHeightMap()
    {
        return heightmap;
    }
    
    public void saveHeigtmap()
    {
        BufferedImage image = new BufferedImage(size,size,BufferedImage.TYPE_INT_RGB);
        
        for(int i = 0; i < size; i++)
            for(int j = 0; j < size; j++)
            {
                int red = (int) (heightmap[size * i + j] * 255);
                int g = (int) (heightmap[size * i + j] * 255);
                int b = (int) (heightmap[size * i + j] * 255);
                int col = (red << 16) | (g << 8) | b;
                image.setRGB(i, j, col);
            }
        
        try {
            File outputfile = new File("height.png");
            ImageIO.write(image, "png", outputfile);
        } catch (IOException e) {
            Console.log(e.getMessage());
        }
    }
    
}
