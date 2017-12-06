/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic;

import insane.jiraffe.basic.Modular;
import insane.jiraffe.geometry.Transform;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class Camera extends Modular {
    
    /**
     * Position , rotation , scale data
     */
    public Transform transform = new Transform();
    
    /**
     * FOV angle
     */
    public float FOV = (float) Math.toRadians(60.0f);
    
    //setters
    public void setFOV(float fov)
    {
        FOV = fov;
    }
    
    //getters
    public float getFOV()
    {
        return FOV;
    }
    
}
