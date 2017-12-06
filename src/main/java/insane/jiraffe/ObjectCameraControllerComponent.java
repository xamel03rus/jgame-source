package insane.jiraffe;

import insane.jiraffe.basic.Component;
import insane.jiraffe.basic.GameObject;
import insane.jiraffe.basic.Input;
import insane.jiraffe.basic.Modular;
import insane.jiraffe.geometry.Space;
import insane.jiraffe.graphic.Camera;
import insane.jiraffe.helpers.Console;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_S;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_W;

/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class ObjectCameraControllerComponent extends Component {
    
    GameObject object = null;
    
    float smoothSpeed = 0.125f;
    
    Vector3f offset = new Vector3f(0,5f,20f);
    
    public ObjectCameraControllerComponent(Modular module) {
        super(module);
    }
    
    @Override
    public void update()
    {
        if(object != null)
        {           
            Camera camera = (Camera) doll;

            Vector3f destination = new Vector3f(object.transform.position).add(offset);

            camera.transform.position.lerp(destination, smoothSpeed);
        }
    }
    
    public void setObject(GameObject obj)
    {
        object = obj;
    }
    
}
