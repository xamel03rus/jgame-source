/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.geometry;

import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class CollisionBox {
    
    /**
     * positions of box 
     */
    Vector3f[] positions = new Vector3f[8];
    
    /**
     * 
     * indexes of box 
     */
    int[] indexes;
    
    int vao;
    int vertex;
    int index;
    
    // getters
    public int getVao()
    {
        return vao;
    }
    public int getVertexVBO()
    {
        return vertex;
    }
    public int getIndexVBO()
    {
        return index;
    }
    public Vector3f[] getPositions()
    {
        return positions;
    }
    public int[] getIndexes()
    {
        return indexes;
    }
    
    //setters
    public void setVao(int id)
    {
        vao = id;
    }
    public void setIndexVBO(int id)
    {
        vertex = id;
    }
    public void setVertexVBO(int id)
    {
        index = id;
    }
    
    public void place(Mesh mesh)
    {
        Vector3f[] vertices = mesh.getVertices();
        Vector3f min = new Vector3f(vertices[0].x,vertices[0].y,vertices[0].z);
        Vector3f max = new Vector3f(vertices[0].x,vertices[0].y,vertices[0].z);
        
        for(Vector3f v : vertices)
        {
            if(v.x < min.x)
                min.x = v.x;
            if(v.y < min.y)
                min.y = v.y;
            if(v.z < min.z)
                min.z = v.z;
            if(v.x > max.x)
                max.x = v.x;
            if(v.y > max.y)
                max.y = v.y;
            if(v.z > max.z)
                max.z = v.z;
        }
        
        // left back bottom
        positions[0] = min;
        // right back bottom
        positions[1] = new Vector3f(max.x,min.y,min.z);
        // left back top
        positions[2] = new Vector3f(min.x,max.y,min.z);
        // right back top
        positions[3] = new Vector3f(max.x,max.y,min.z);
        // left front bottom
        positions[4] = new Vector3f(min.x,min.y,max.z);
        // right front bottom
        positions[5] = new Vector3f(max.x,min.y,max.z);
        // left front top
        positions[6] = new Vector3f(min.x,max.y,max.z);
        // right front top
        positions[7] = max;
        
        indexes = new int []{
            // front
            4,5,6, 6,5,7,
            // left
            0,4,2, 2,4,6,
            // top
            2,6,7, 7,3,2,
            // right
            5,1,7, 7,1,3,
            // bottom
            4,5,0, 5,1,0,
            // back
            0,1,2, 2,1,3
        };
    }
    
}
