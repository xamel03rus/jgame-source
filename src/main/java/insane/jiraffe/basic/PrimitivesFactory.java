/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;

import insane.jiraffe.graphic.Material;
import insane.jiraffe.geometry.Mesh;
import insane.jiraffe.geometry.Terrain;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class PrimitivesFactory {
    
    public static GameObject createPlane(float width,float deep)
    {
        Mesh m;
        
        Vector3f[] vs;
        Vector3f[] vn;
        int[] indexes;
        float[] textCoords;
        
        vs = new Vector3f[] {
            new Vector3f(0f,0,0f),
            new Vector3f(0f + width,0,0f),
            new Vector3f(0f,0,0f + deep),
            new Vector3f(0f + width,0,0f + deep),
        };
        
        vn = new Vector3f[] {
            new Vector3f(0.000000f, 1.000000f, 0.000000f),
            new Vector3f(0.000000f, 1.000000f, 0.000000f),
            new Vector3f(0.000000f, 1.000000f, 0.000000f),
            new Vector3f(0.000000f, 1.000000f, 0.000000f),
            new Vector3f(0.000000f, 1.000000f, 0.000000f),
            new Vector3f(0.000000f, 1.000000f, 0.000000f),
        };
        
        indexes = new int[]{
            2,1,0, 2,3,1
        };
        
        textCoords = new float[] {
            0.0f, 0.0f,
            0.0f, 1.0f,
            1.0f, 1.0f,
            1.0f, 0.0f,
        };
        
        Material defaultMaterial = new Material();
        
        m = new Mesh(vs,vn,indexes,textCoords);
        m.setMaterial(defaultMaterial);
        
        GameObject obj = new GameObject();
        
        obj.setMesh(m);
        
        return obj;
    }
    
    public static Terrain generateTerrain(int width,int height)
    {
        Vector3f[] v = new Vector3f[width * height];
        //Vector3f[] vn = new Vector3f[width * height * 6];
        Vector3f[] vn = new Vector3f[width * height];
        int[] index = new int[width * height * 6];
        float[] texture = new float[2];
        
        for(int i = 0; i < width; i++)
            for(int j = 0; j < height; j++)
            {
                v[i * width + j] = new Vector3f(j * 5f,0,5f * i);
                vn[i * width + j] = new Vector3f(0,1f,0);
            }
        
        for(int i = 0; i < width - 1; i++)
            for(int j = 0; j < height - 1; j++)
            {
                index[i * width * 6 + j * 6] = ((i+1) * width) + j + 1;
                index[i * width * 6 + j * 6 + 1] = i * width + j + 1;
                index[i * width * 6 + j * 6 + 2] = i * width + j;
                
                index[i * width * 6 + j * 6 + 3] = ((i+1) * width) + j + 1;
                index[i * width * 6 + j * 6 + 4] = i * width + j;
                index[i * width * 6 + j * 6 + 5] = ((i+1) * width) + j;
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
    
    public static Terrain generateTerrainFromHeightMap(float[] heightmap,int size)
    {
        Vector3f[] v = new Vector3f[size * size];
        Vector3f[] vn = new Vector3f[(size-1) * (size-1) * 2];
        int[] index = new int[(size-1) * (size-1) * 6];
        float[] texture = new float[2];
        
        float step = 1000f / size;
        
        for(int i = 0; i < size; i++)
            for(int j = 0; j < size; j++)
                v[i * size + j] = new Vector3f(j * step,heightmap[i * size + j],step * i);
        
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
