/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic;

import insane.jiraffe.geometry.Transform;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class Light {
    
    public Transform transform = new Transform();
    
    private Vector3f color = new Vector3f(1f,1f,1f);
    
    public Vector3f getColor()
    {
        return color;
    }
    
}
