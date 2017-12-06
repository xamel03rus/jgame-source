/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe;

import insane.jiraffe.basic.Component;
import insane.jiraffe.basic.Input;
import insane.jiraffe.basic.Modular;
import insane.jiraffe.basic.GameObject;
import insane.jiraffe.basic.Scene;
import insane.jiraffe.geometry.RayCast;
import insane.jiraffe.geometry.Space;
import insane.jiraffe.graphic.Window;
import insane.jiraffe.gui.GUI;
import insane.jiraffe.helpers.Console;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import static org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_1;
import static org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_2;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class MousePickerComponent extends Component {
    
    public MousePickerComponent(Modular module)
    {
        super(module);
    }
    
    @Override
    public void update()
    {
        if(Input.isMouseButtonDown(GLFW_MOUSE_BUTTON_1))
        {
            GUI.getInstance().click(Input.getCursorPosition()[0], Input.getCursorPosition()[1]);
        }
//        if(Input.isMouseButtonDown(GLFW_MOUSE_BUTTON_1))
//        {
//            RayCast raycast = new RayCast();
//            
//            float x = 2f * Input.getCursorPosition()[0] / Window.sizes[0] - 1f;
//            float y = 1f - 2f * Input.getCursorPosition()[1] / Window.sizes[1];
//
//            Matrix4f m = new Matrix4f(Space.getInstance().getProjectionSpace()).invert();
//            Vector4f eye = m.transform(new Vector4f(x,y,-1f,1f));
//            m = new Matrix4f(Space.getInstance().getViewSpace()).invert();
//            Vector4f w = m.transform(new Vector4f(eye.x,eye.y,-1f,0f));
//            Vector3f ww = new Vector3f(w.x,w.y,w.z).normalize();
//            
//            Scene scene = (Scene) doll;
//            
//            GameObject obj = raycast.collide(scene.getCurrentCamera().transform.position,ww, scene.getObjects());
//            
//            if(obj != null)
//            {
//                obj.selected = true;
//                
//                for(GameObject o : scene.getObjects())
//                    if(o != obj)
//                        o.selected = false;
//            }
//        }
        
        if(Input.isMouseButtonDown(GLFW_MOUSE_BUTTON_2))
        {
            
        }
    }
    
}
