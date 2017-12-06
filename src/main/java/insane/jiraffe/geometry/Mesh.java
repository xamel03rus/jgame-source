/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.geometry;

import insane.jiraffe.graphic.Material;
import insane.jiraffe.basic.interfaces.Simple;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class Mesh extends Simple {
    
    private int vao;
    private int index;
    private int vertex;
    private int nvertex;
    private int tvertex;
    
    Material material;

    Vector3f[] vertices;
    Vector3f[] vnormals;
    int[] indexes;
    float[] textureCoord;
    
    /**
     * 1 - vertex array, vertext normals array, indexes array, textureCoords array
     * @param v
     * @param vn
     * @param i
     * @param t 
     */
    public Mesh(Vector3f[] v,Vector3f[] vn,int[] i,float[] t)
    {
        vertices = v;
        vnormals = vn;
        indexes = i;
        textureCoord = t;
    }
    
    // getters data
    public Vector3f[] getVertices()
    {
        return vertices;
    }
    public Vector3f[] getNormals()
    {
        return vnormals;
    }
    public int[] getIndexes()
    {
        return indexes;
    }
    public float[] getTextureCoord()
    {
        return textureCoord;
    }
    public Material getMaterial()
    {
        return material;
    }
    
    // getters buffers id
    public int getVao()
    {
        return vao;
    }
    public int getVboVertices()
    {
        return vertex;
    }
    public int getVboNormals()
    {
        return nvertex;
    }
    public int getVboIndexes()
    {
        return index;
    }
    public int getVboTextureCoord()
    {
        return tvertex;
    }
    
    // setters data
    public void setVertices(Vector3f[] vert)
    {
        vertices = vert;
    }
    public void setNormals(Vector3f[] n)
    {
        vnormals = n;
    }
    public void setIndexes(int[] indexs)
    {
        indexes = indexs;
    }
    public void setTextureCoord(float [] textCoord)
    {
        textureCoord = textCoord;
    }
    public void setMaterial(Material m)
    {
        material = m;
    }
    
    // setters buffer ids
    public void setVao(int id)
    {
        vao = id;
    }
    public void setVboVertices(int id)
    {
        vertex = id;
    }
    public void setVboNormals(int vn)
    {
        nvertex = vn;
    }
    public void setVboIndexes(int id)
    {
        index = id;
    }
    public void setVboTextureCoord(int id)
    {
        tvertex = id;
    }
}
