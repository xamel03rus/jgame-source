/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.geometry;

import insane.jiraffe.basic.GameObject;
import static java.lang.Math.abs;
import java.util.ArrayList;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */

public class Terrain extends GameObject {
    
    public static int CHUNKCOUNT = 1;
    public static int CHUNKSIZE = 256;
    public static float CELLSIZE = 20f;
    public static int SHOWAROUND = 2;
    
    ArrayList<Chunk> chunks = new ArrayList<>();
    
    public Chunk current = null;

    public void create()
    {        
        for(int i = 0; i < CHUNKCOUNT; i++)
            for(int j = 0; j < CHUNKCOUNT; j++)
            {
                Chunk c = new Chunk();
                c.i = i;
                c.j = j;
                
                chunks.add(c);
            }
        
        current = chunks.get(0);
    }
    
    public float calcHeight(Vector3f p)
    {
        
//            float x = (abs(p.x) - abs(position.x)) / CELLSIZE;
//            float z = (abs(p.z) - abs(position.z)) / CELLSIZE;
//            
//            float left;
//            float right;
//            
//            if(position.x + (int) x * CELLSIZE > p.x)
//            {
//                left = position.x + (int) (x - 1) * CELLSIZE;
//                right = position.x + (int) x * CELLSIZE;
//            }
//            else
//            {
//                left = position.x + (int) x * CELLSIZE;
//                right = position.x + (int) (x + 1) * CELLSIZE;
//            }
//            
//            float difference = abs(left - right);
//            float offset = x - right;

        return 0;
    }
    
    public ArrayList<Chunk> getChunks()
    {
        return chunks;
    }

    public class Chunk {
        
        int i;
        int j;
        
    }
    
}
