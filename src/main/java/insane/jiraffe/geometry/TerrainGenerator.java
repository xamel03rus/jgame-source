/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.geometry;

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
    
    public static float R = 1f;
    public static int size;
    public static int counter = 1;
    
    /**
     * Размерность карты степень двойки
     * @param n
     * @return float[]
     */
    public static float[] DiamondSquare(int n)
    {
        size = n + 1;
        float[] map = new float[size * size]; 
        
        Random random = new Random(System.currentTimeMillis());
        
        map[0] = random.nextFloat();
        map[size-1] = random.nextFloat();
        map[size * (size - 1)] = random.nextFloat();
        map[size * size - 1] = random.nextFloat();
        
        int iter = size - 1;
        
        while(iter > 1)
        {
            for(int i = 0; i < size - 2; i += iter)
            {
                for(int j = 0; j < size - 2; j += iter)
                {
                    square(map,j ,iter + j,i,i + iter);
                    diamond(map,iter,j ,iter + j,i,i + iter);
                }
            }
            
            counter++;
            iter /= 2;
        }
        
        BufferedImage image = new BufferedImage(n,n,BufferedImage.TYPE_INT_RGB);
        
        for(int i = 0; i < n; i++)
            for(int j = 0; j < n; j++)
            {
                int red = (int) (map[n * i + j] * 255);
                int g = (int) (map[n * i + j] * 255);
                int b = (int) (map[n * i + j] * 255);
                int col = (red << 16) | (g << 8) | b;
                image.setRGB(i, j, col);
            }
        
        try {
            File outputfile = new File("height.png");
            ImageIO.write(image, "png", outputfile);
        } catch (IOException e) {
            Console.log(e.getMessage());
        }
        
        return map;
    }
    
    public static void square(float[] map, int xleft, int xright,int yleft,int yright)
    {
        int xcenter = (xleft + xright) / 2;
        int ycenter = (yleft + yright) / 2;
        
        float middle = 
                (map[yleft * size + xleft] +
                map[yleft * size + xright] +
                map[yright * size + xleft] +
                map[yright * size + xright]) * 0.25f;
        
        map[ycenter * size + xcenter] = middle + offset(R);
    }
    
    public static void diamond(float[] map,int iter, int xleft, int xright,int yleft,int yright)
    {
        int xcenter = (xleft + xright) / 2;
        int ycenter = (yleft + yright) / 2;
        
        float curr_middle;

        curr_middle = (map[yleft * size + xleft] +
                              map[ycenter * size + xcenter] +
                              map[yleft * size + xright]);
        
        if(yleft > 0)
            curr_middle += map[(yleft - iter) * size + xcenter];
            
        map[yleft * size + xcenter] = curr_middle * 0.25f + offset(R);
        
        curr_middle = (map[yleft * size + xleft] +
                              map[yright * size + xleft] +
                              map[ycenter * size + xcenter]) * 0.25f;
        
        if(xleft > 0)
            curr_middle += map[yleft * size + xleft - iter];
        
        map[ycenter * size + xleft] = curr_middle * 0.25f + offset(R);
        
        if(yright == size)
        {
            curr_middle = (map[yright * size + xleft] +
                                  map[ycenter * size + xcenter] +
                                  map[yright * size + xright]) * 0.25f;
            
            map[yright * size + xcenter] = curr_middle + offset(R);
        }
        
        if(xright == size)
        {
            curr_middle = (map[yleft * size + xright] +
                                  map[yright * size + xright] +
                                  map[ycenter * size + xcenter]) * 0.25f;
            map[ycenter * size + xright] = curr_middle + offset(R);
        }
    }
    
    static float offset(float smooth)
    {
        int sign;
        double reduce;

        sign = new Random().nextFloat() > 0.5 ? 1 : -1;
        reduce = 1;

        for(int i = 0; i < counter; i++)
            reduce *= pow(2, -smooth);

        return (float) (sign * new Random().nextFloat() * reduce);
    }
    
    private static final float AMPLITUDE = 75f;
    private static final int OCTAVES = 3;
    private static final float ROUGHNESS = 0.3f;
 
    private Random random = new Random();
    private int seed = random.nextInt(1000000000);
    private int xOffset = 0;
    private int zOffset = 0;
 
    //only works with POSITIVE gridX and gridZ values!
    public void PerlinNoize(int gridX, int gridZ, int vertexCount, int seed) {
        this.seed = seed;
        
        xOffset = size * (vertexCount-1);
        zOffset = size * (vertexCount-1);
    }
 
    public float generateHeight(int x, int z) {
        float total = 0;
        float d = (float) Math.pow(2, OCTAVES-1);
        for(int i=0;i<OCTAVES;i++){
            float freq = (float) (Math.pow(2, i) / d);
            float amp = (float) Math.pow(ROUGHNESS, i) * AMPLITUDE;
            total += getInterpolatedNoise((x+xOffset)*freq, (z + zOffset)*freq) * amp;
        }
        return total;
    }
     
    private float getInterpolatedNoise(float x, float z){
        int intX = (int) x;
        int intZ = (int) z;
        float fracX = x - intX;
        float fracZ = z - intZ;
         
        float v1 = getSmoothNoise(intX, intZ);
        float v2 = getSmoothNoise(intX + 1, intZ);
        float v3 = getSmoothNoise(intX, intZ + 1);
        float v4 = getSmoothNoise(intX + 1, intZ + 1);
        float i1 = interpolate(v1, v2, fracX);
        float i2 = interpolate(v3, v4, fracX);
        return interpolate(i1, i2, fracZ);
    }
     
    private float interpolate(float a, float b, float blend){
        double theta = blend * Math.PI;
        float f = (float)(1f - Math.cos(theta)) * 0.5f;
        return a * (1f - f) + b * f;
    }
 
    private float getSmoothNoise(int x, int z) {
        float corners = (getNoise(x - 1, z - 1) + getNoise(x + 1, z - 1) + getNoise(x - 1, z + 1)
                + getNoise(x + 1, z + 1)) / 16f;
        float sides = (getNoise(x - 1, z) + getNoise(x + 1, z) + getNoise(x, z - 1)
                + getNoise(x, z + 1)) / 8f;
        float center = getNoise(x, z) / 4f;
        return corners + sides + center;
    }
 
    private float getNoise(int x, int z) {
        random.setSeed(x * 49632 + z * 325176 + seed);
        return random.nextFloat() * 2f - 1f;
    }
    
}
