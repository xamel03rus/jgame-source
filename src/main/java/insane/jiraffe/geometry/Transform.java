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
public class Transform {
    public Vector3f position;
    public Vector3f rotation;
    public float scale;
    
    public Transform()
    {
        position = new Vector3f();
        rotation = new Vector3f();
        scale = 1f;
    }
}
