/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;


import insane.jiraffe.geometry.CollisionBox;
import insane.jiraffe.geometry.Mesh;
import insane.jiraffe.geometry.Transform;
import insane.jiraffe.physics.Unit;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class GameObject extends Modular {
    
    /**
     * Position , rotation , scale data
     */
    public Transform transform = new Transform();
    
    public Unit physics = new Unit();
    
    public CollisionBox collisionBox = new CollisionBox();
    
    /**
     * Mesh object
     */
    protected Mesh mesh;
    
    public boolean selected;
    
    public Mesh getMesh()
    {
        return mesh;
    }
    
    public void setMesh(Mesh m)
    {
        mesh = m;
        
        collisionBox.place(mesh);
    }
    
}
