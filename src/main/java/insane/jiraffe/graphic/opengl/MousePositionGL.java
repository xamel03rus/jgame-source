/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic.opengl;

import insane.jiraffe.basic.Input;
import org.lwjgl.glfw.GLFWCursorPosCallback;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class MousePositionGL extends GLFWCursorPosCallback {

    @Override
    public void invoke(long window, double x, double y) {
        Input.prevCursorPosition[0] = Input.cursorPosition[0];
        Input.prevCursorPosition[1] = Input.cursorPosition[1];
        Input.cursorPosition[0] = (float) x;
        Input.cursorPosition[1] = (float) y;
    }
    
}
