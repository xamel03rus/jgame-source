/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic.opengl;

import insane.jiraffe.basic.Input;
import static org.lwjgl.glfw.GLFW.GLFW_PRESS;
import static org.lwjgl.glfw.GLFW.GLFW_RELEASE;
import org.lwjgl.glfw.GLFWMouseButtonCallback;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class MouseButtonGL extends GLFWMouseButtonCallback {

    @Override
    public void invoke(long window, int button, int action, int mod) {

        Input.mouseButtons[button] = action == GLFW_PRESS;
        
    }
    
}
