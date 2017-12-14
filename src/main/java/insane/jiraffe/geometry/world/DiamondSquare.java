/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package insane.jiraffe.geometry.world;

import static java.lang.Math.pow;
import java.util.Random;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class DiamondSquare {
    
    static float R;
    static int size;
    static int counter = 1;
    
    static Random random = new Random(System.currentTimeMillis());
    
    public static float[] generate(int n,float r)
    {
        size = n + 1;
        R = r;

        float[] map = new float[size * size]; 

        map[0] = random.nextFloat();
        map[size-1] = random.nextFloat();
        map[size * (size - 1)] = random.nextFloat();
        map[size * size - 1] = random.nextFloat();
        
        int step = size - 1;
        
        while(step > 1)
        {
            square(map,step);
            diamond(map,step);
            
            counter++;
            step /= 2;
        }
        
        return map;
    }
    
    public static void square(float[] map, int step)
    {
        int quadStep = step / 2;
        
        for(int i = 0; i < size - 1; i+=step)
            for(int j = 0; j < size - 1; j+=step)
            {
                float middle = (map[i * size + j] +
                        map[i * size + j + step] +
                        map[i + step * size + j] +
                        map[i + step * size + j + step]) * 0.25f;

                map[(i + quadStep) * size + j + quadStep] = middle + offset(R);
            }
    }
    
    public static void diamond(float[] map,int step)
    {  
        int quadStep = step / 2;
        
        for(int i = 0; i < size - 1; i+= step)
        {
            for(int j = quadStep; j < size -1; j+= step)
            {
                float middle = map[i * size + j - quadStep] + map[i * size + j + quadStep];
                
                if(i > 0)
                    middle += map[(i - quadStep) * size + j];
                if(i < size - 1)
                    middle += map[(i + quadStep) * size + j];
                
                map[i * size + j] = middle * 0.25f + offset(R);
            }
        }
        
        for(int i = quadStep; i < size - 1; i+= step)
        {
            for(int j = 0; j < size - 1; j+=step)
            {
                float middle = map[(i - quadStep) * size + j] + map[(i + quadStep) * size + j];
                
                if(j > 0)
                    middle += map[i * size + j - quadStep];
                if(j < size - 1)
                    middle += map[i * size + j + quadStep];
                
                map[i * size + j] = middle * 0.25f + offset(R);
            }
        }
    }
    
    static float offset(float smooth)
    {
        float sign;
        float reduce;

        sign = random.nextFloat() > 0.5 ? 1 : -1;
        reduce = 1f;

        for(int i = 0; i < counter; i++)
            reduce *= pow(2, -smooth);

        return sign * random.nextFloat() * reduce;
    }
    
}
