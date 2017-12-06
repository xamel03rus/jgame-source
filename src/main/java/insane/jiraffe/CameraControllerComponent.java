/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe;

import insane.jiraffe.basic.Component;
import insane.jiraffe.basic.Input;
import insane.jiraffe.basic.Modular;
import insane.jiraffe.geometry.Space;
import insane.jiraffe.graphic.Camera;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_A;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_C;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_D;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_E;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_Q;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_S;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_W;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_Z;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class CameraControllerComponent extends Component {

    public CameraControllerComponent(Modular module) {
        super(module);
    }

    @Override
    public void update() {
        Camera camera = (Camera) doll;
        
        Matrix4f viewSpace = new Matrix4f(Space.getInstance().getViewSpace());
        Vector3f backward = viewSpace.positiveZ(new Vector3f());
        Vector3f forward = new Vector3f(backward).negate();
        
        backward.normalize().mul(0.5f);
        forward.normalize().mul(0.5f);
        
        if(Input.isKeyDown(GLFW_KEY_W))
            camera.transform.position.add(forward);
        if(Input.isKeyDown(GLFW_KEY_S))
            camera.transform.position.add(backward);
        if(Input.isKeyDown(GLFW_KEY_A))
            camera.transform.rotation.add(new Vector3f(0,-1f,0));
        if(Input.isKeyDown(GLFW_KEY_D))
            camera.transform.rotation.add(new Vector3f(0,1f,0));
        if(Input.isKeyDown(GLFW_KEY_Q))
            camera.transform.position.add(new Vector3f(0,-0.2f,0));
        if(Input.isKeyDown(GLFW_KEY_E))
            camera.transform.position.add(new Vector3f(0,0.2f,0));
        if(Input.isKeyDown(GLFW_KEY_Z))
            camera.transform.rotation.add(new Vector3f(-0.5f,0,0));
        if(Input.isKeyDown(GLFW_KEY_C))
            camera.transform.rotation.add(new Vector3f(0.5f,0,0));
    }

}
