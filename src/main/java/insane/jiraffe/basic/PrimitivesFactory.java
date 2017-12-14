/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;

import insane.jiraffe.graphic.Material;
import insane.jiraffe.geometry.Mesh;
import insane.jiraffe.geometry.Terrain;
import insane.jiraffe.geometry.Terrain.Chunk;
import java.util.ArrayList;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class PrimitivesFactory {
    
    public static Terrain createPlane(int chunkCount)
    {
        Terrain t = new Terrain();
        Terrain.CHUNKCOUNT = chunkCount;
        t.create();
        
        int size = Terrain.CHUNKCOUNT * Terrain.CHUNKSIZE;
        
        Vector3f[] v = new Vector3f[size * size];
        Vector3f[] vn = new Vector3f[size * size * 2];
        int[] indexes = new int [size * size * 6];
        float[] texture = new float[2];
        
        for(int i = 0; i < size; i++)
            for(int j = 0; j < size; j++)
                v[i * size + j] = new Vector3f(j * Terrain.CELLSIZE,0,i * Terrain.CELLSIZE);
        
        for(int i = 0; i < size * size * 2; i++)
            vn[i] = new Vector3f(0,1,0);
        
        for(int i = 0; i < size - 1; i++)
            for(int j = 0; j < size - 1; j++)
            {
                indexes[i * size * 6 + j * 6] = ((i+1) * size) + j + 1;
                indexes[i * size * 6 + j * 6 + 1] = i * size + j + 1;
                indexes[i * size * 6 + j * 6 + 2] = i * size + j;
                
                indexes[i * size * 6 + j * 6 + 3] = ((i+1) * size) + j + 1;
                indexes[i * size * 6 + j * 6 + 4] = i * size + j;
                indexes[i * size * 6 + j * 6 + 5] = ((i+1) * size) + j;
            }
        
        texture[0] = 0f;
        texture[1] = 1f;
        
        Mesh m = new Mesh(v,vn,indexes,texture);
        Material material = new Material();
        m.setMaterial(material);
        t.setMesh(m);
        
        return t;
    }
    
    public static Terrain generateTerrainFromHeightMap(float[] heightmap,int size)
    {
        Vector3f[] v = new Vector3f[size * size];
        Vector3f[] vn = new Vector3f[(size-1) * (size-1) * 2];
        int[] index = new int[(size-1) * (size-1) * 6];
        float[] texture = new float[2];
        
        float step = 1000f / size;
        
        for(int i = 0; i < size; i++)
            for(int j = 0; j < size; j++)
                v[i * size + j] = new Vector3f(j * step,heightmap[i * size + j] * 127,step * i);
        
        Vector3f a;
        Vector3f b;
        Vector3f c;
        Vector3f cross;
        
        for(int i = 0; i < size-1; i++)
        {
            for(int j = 0; j < size-1; j++)
            {
                a = new Vector3f(v[((i+1) * size) + j + 1]);
                b = new Vector3f(v[i * size + j + 1]);
                c = new Vector3f(v[i * size + j]);
                
                a = a.sub(c);
                b = b.sub(c);
                cross = a.cross(b);
                
                vn[i * (size-1) * 2 + j * 2] = cross;
                
                a = new Vector3f(v[((i+1) * size) + j + 1]);
                b = new Vector3f(v[i * size + j]);
                c = new Vector3f(v[((i+1) * size) + j]);
                
                a = a.sub(c);
                b = b.sub(c);
                cross = a.cross(b);
                
                vn[i * (size-1) * 2 + j * 2 + 1] = cross;
            }
        }
        
        for(int i = 0; i < size-1; i++)
            for(int j = 0; j < size-1; j++)
            {
                index[i * (size-1) * 6 + j * 6] = ((i+1) * size) + j + 1;
                index[i * (size-1) * 6 + j * 6 + 1] = i * size + j + 1;
                index[i * (size-1) * 6 + j * 6 + 2] = i * size + j;
                
                index[i * (size-1) * 6 + j * 6 + 3] = ((i+1) * size) + j + 1;
                index[i * (size-1) * 6 + j * 6 + 4] = i * size + j;
                index[i * (size-1) * 6 + j * 6 + 5] = ((i+1) * size) + j;
            }
        
        texture[0] = 0f;
        texture[1] = 0f;
        
        Mesh m = new Mesh(v,vn,index,texture);
        Material material = new Material();
        m.setMaterial(material);
        
        Terrain t = new Terrain();
        t.setMesh(m);
        
        return t;
    }
    
}
