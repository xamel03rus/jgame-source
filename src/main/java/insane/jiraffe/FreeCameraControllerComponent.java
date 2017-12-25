/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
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
public class FreeCameraControllerComponent extends Component {
    
    public FreeCameraControllerComponent(Modular module) {
        super(module);
    }
    
    @Override
    public void update()
    {
        Camera camera = (Camera) doll;
        
        Vector3f forward = new Matrix4f(Space.getInstance().getViewSpace()).positiveZ(new Vector3f()).negate().normalize();
        Vector3f backward = new Vector3f(forward).negate();
        
        if(Input.isKeyDown(GLFW_KEY_W))
            camera.transform.position.add(forward.mul(1.5f));
        if(Input.isKeyDown(GLFW_KEY_S))
            camera.transform.position.add(backward.mul(1.5f));
        if(Input.isKeyDown(GLFW_KEY_A))
            camera.transform.rotation.add(new Vector3f(0,-1f,0));
        if(Input.isKeyDown(GLFW_KEY_D))
            camera.transform.rotation.add(new Vector3f(0,1f,0));
        if(Input.isKeyDown(GLFW_KEY_Q))
            camera.transform.rotation.add(new Vector3f(1f,0,0));
        if(Input.isKeyDown(GLFW_KEY_E))
            camera.transform.rotation.add(new Vector3f(-1f,0,0));
        if(Input.isKeyDown(GLFW_KEY_Z))
            camera.transform.position.add(new Vector3f(0,-1f,0));
        if(Input.isKeyDown(GLFW_KEY_C))
            camera.transform.position.add(new Vector3f(0,1f,0));
    }
    
}
