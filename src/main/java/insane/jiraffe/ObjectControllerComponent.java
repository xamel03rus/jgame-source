/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe;

import insane.jiraffe.basic.Component;
import insane.jiraffe.basic.GameObject;
import insane.jiraffe.basic.Input;
import insane.jiraffe.basic.Modular;
import insane.jiraffe.geometry.Space;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_DOWN;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_SPACE;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_UP;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class ObjectControllerComponent extends Component {

    float speed = 0.05f;
    
    public ObjectControllerComponent(Modular module) {
        super(module);
    }
    
    @Override
    public void update()
    {
        Matrix4f viewSpace = new Matrix4f(Space.getInstance().getViewSpace());
        Vector3f forward = viewSpace.positiveZ(new Vector3f()).negate();
        Vector3f backward = viewSpace.positiveZ(new Vector3f());
        Vector3f left = new Vector3f(forward.z, forward.y, -forward.x);
        Vector3f right = new Vector3f(left).negate();
        
        backward.normalize().mul(speed);
        forward.normalize().mul(speed);
        left.normalize().mul(speed);
        right.normalize().mul(speed);
        
        GameObject object = (GameObject) doll;
        
        forward.y = 0;
        backward.y = 0;
        left.y = 0;
        right.y = 0;
        
        if(Input.isKeyDown(GLFW_KEY_UP))
            object.transform.position.add(forward);
        if(Input.isKeyDown(GLFW_KEY_DOWN))
            object.transform.position.add(backward);
        if(Input.isKeyDown(GLFW_KEY_LEFT))
            object.transform.position.add(left);
        if(Input.isKeyDown(GLFW_KEY_RIGHT))
            object.transform.position.add(right);
        if(Input.isKeyDown(GLFW_KEY_SPACE))
        {
            object.physics.v = new Vector3f(0,0.02f,0);
        }
    }
    
}
