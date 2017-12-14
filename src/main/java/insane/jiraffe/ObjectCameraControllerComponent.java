package insane.jiraffe;

import insane.jiraffe.basic.Component;
import insane.jiraffe.basic.GameObject;
import insane.jiraffe.basic.Input;
import insane.jiraffe.basic.Modular;
import insane.jiraffe.graphic.Camera;
import insane.jiraffe.helpers.Console;
import static java.lang.Math.cos;
import static java.lang.Math.sin;
import org.joml.Vector3f;
import static org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_2;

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
    float offset = 10f;
    
    static float theta = 0;
    static float phi = 0;
    
    public ObjectCameraControllerComponent(Modular module) {
        super(module);
    }
    
    @Override
    public void update()
    {
        if(object != null)
        {           
            Camera camera = (Camera) doll;

            float distance = new Vector3f(object.transform.position).distance(camera.transform.position);
            
//            if(distance > offset)
//            {
//                Vector3f destination = new Vector3f(Space.getInstance().getViewSpace().positiveZ(new Vector3f()).negate());
//                destination.mul(distance - offset);
//                
//                Console.log(destination);
//                camera.transform.position.lerp(destination, smoothSpeed);
//            }

            if(Input.isMouseButtonDown(1))
            {
                theta += (Input.cursorPosition[0] - Input.prevCursorPosition[0]) * 0.25f;
                phi   += (Input.cursorPosition[1] - Input.prevCursorPosition[1]) * 0.125f;

                float eyeX = (float) (object.transform.position.x + offset*sin(Math.toRadians(theta)));
                float eyeZ = (float) (object.transform.position.z + offset*cos(Math.toRadians(theta)));
                
                camera.transform.position = new Vector3f(eyeX,camera.transform.position.y,eyeZ);
                camera.transform.rotation.x = -phi;
                camera.transform.rotation.y = -theta;
            }
        }
    }
    
    public void setObject(GameObject obj)
    {
        object = obj;
    }
    
}
