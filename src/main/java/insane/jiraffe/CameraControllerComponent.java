/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe;

import static insane.jiraffe.ObjectCameraControllerComponent.phi;
import static insane.jiraffe.ObjectCameraControllerComponent.theta;
import insane.jiraffe.basic.Component;
import insane.jiraffe.basic.Input;
import insane.jiraffe.basic.Modular;
import insane.jiraffe.geometry.Space;
import insane.jiraffe.graphic.Camera;
import static java.lang.Math.cos;
import static java.lang.Math.sin;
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

    float phi = 0;
    float smoothSpeed = 0.125f;
    
    public CameraControllerComponent(Modular module) {
        super(module);
    }

    @Override
    public void update() {
        Camera camera = (Camera) doll;
        
        if(Input.isMouseButtonDown(0))
        {
            float x = (Input.cursorPosition[0] - Input.prevCursorPosition[0]) * 0.5f;
            float z = (Input.cursorPosition[1] - Input.prevCursorPosition[1]) * 0.5f;
            
            Vector3f destination = new Vector3f(camera.transform.position.x - x,camera.transform.position.y,camera.transform.position.z - z);
            
            camera.transform.position.lerp(destination, smoothSpeed);
        }
        if(Input.isMouseButtonDown(1))
        {
            theta += (Input.cursorPosition[0] - Input.prevCursorPosition[0]) * 0.25f;
            phi  += (Input.cursorPosition[1] - Input.prevCursorPosition[1]) * 0.125f;

            camera.transform.rotation.x = -phi;
        }
    }

}
