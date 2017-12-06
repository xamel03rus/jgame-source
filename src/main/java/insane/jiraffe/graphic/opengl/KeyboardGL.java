/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic.opengl;
import insane.jiraffe.basic.Input;
import static org.lwjgl.glfw.GLFW.GLFW_RELEASE;
import org.lwjgl.glfw.GLFWKeyCallback;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class KeyboardGL extends GLFWKeyCallback {

    @Override
    public void invoke(long window, int key, int scancode, int action, int mods) {
        Input.keys[key] = action != GLFW_RELEASE;
    }

}
