/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;

import insane.jiraffe.basic.interfaces.Simple;
import insane.jiraffe.basic.interfaces.Variable;
import insane.jiraffe.geometry.Mesh;
import insane.jiraffe.geometry.Transform;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class GameObject extends Simple implements Variable {
    
    /**
     * Position , rotation , scale data
     */
    public Transform transform = new Transform();
    
    /**
     * Mesh object
     */
    protected Mesh mesh;
    
    public boolean selected;
    
    public GameObject()
    {
        
    }
    
    @Override
    public void update()
    {
        
    }

    @Override
    public void up() {
        
    }

    @Override
    public void firstUpdate() {
        
    }

    @Override
    public void lastUpdate() {
        
    }

    @Override
    public void down() {
        
    }
    
    public Mesh getMesh()
    {
        return mesh;
    }
    
    public void setMesh(Mesh m)
    {
        mesh = m;
    }
    
}
