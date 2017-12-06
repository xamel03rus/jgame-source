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
import static org.lwjgl.glfw.GLFW.GLFW_KEY_A;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_D;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_S;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_W;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class ObjectControllerComponent extends Component {

    float speed = 0.5f;
    
    public ObjectControllerComponent(Modular module) {
        super(module);
    }
    
    @Override
    public void update()
    {
        Matrix4f viewSpace = new Matrix4f(Space.getInstance().getViewSpace());
        Vector3f backward = viewSpace.positiveZ(new Vector3f());
        Vector3f forward = new Vector3f(backward).negate();
        Vector3f left = new Vector3f(forward.z, forward.y, -forward.x);
        Vector3f right = new Vector3f(left).negate();
        
        backward.normalize().mul(speed);
        forward.normalize().mul(speed);
        left.normalize().mul(speed);
        right.normalize().mul(speed);
        
        GameObject object = (GameObject) doll;
        
        if(Input.isKeyDown(GLFW_KEY_W))
            object.transform.position.add(forward);
        if(Input.isKeyDown(GLFW_KEY_S))
            object.transform.position.add(backward);
        if(Input.isKeyDown(GLFW_KEY_A))
            object.transform.position.add(left);
        if(Input.isKeyDown(GLFW_KEY_D))
            object.transform.position.add(right);
    }
    
}
