/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic.opengl;

import insane.jiraffe.graphic.Window;
import static org.lwjgl.glfw.Callbacks.glfwFreeCallbacks;
import static org.lwjgl.glfw.GLFW.GLFW_BLUE_BITS;
import static org.lwjgl.glfw.GLFW.GLFW_DECORATED;
import static org.lwjgl.glfw.GLFW.GLFW_FALSE;
import static org.lwjgl.glfw.GLFW.GLFW_GREEN_BITS;
import static org.lwjgl.glfw.GLFW.GLFW_RED_BITS;
import static org.lwjgl.glfw.GLFW.GLFW_REFRESH_RATE;
import static org.lwjgl.glfw.GLFW.GLFW_RESIZABLE;
import static org.lwjgl.glfw.GLFW.GLFW_SAMPLES;
import static org.lwjgl.glfw.GLFW.GLFW_TRUE;
import static org.lwjgl.glfw.GLFW.GLFW_VISIBLE;
import static org.lwjgl.glfw.GLFW.glfwCreateWindow;
import static org.lwjgl.glfw.GLFW.glfwDefaultWindowHints;
import static org.lwjgl.glfw.GLFW.glfwDestroyWindow;
import static org.lwjgl.glfw.GLFW.glfwGetPrimaryMonitor;
import static org.lwjgl.glfw.GLFW.glfwGetVideoMode;
import static org.lwjgl.glfw.GLFW.glfwMakeContextCurrent;
import static org.lwjgl.glfw.GLFW.glfwPollEvents;
import static org.lwjgl.glfw.GLFW.glfwSetFramebufferSizeCallback;
import static org.lwjgl.glfw.GLFW.glfwShowWindow;
import static org.lwjgl.glfw.GLFW.glfwSwapBuffers;
import static org.lwjgl.glfw.GLFW.glfwWindowHint;
import static org.lwjgl.glfw.GLFW.glfwWindowShouldClose;
import org.lwjgl.glfw.GLFWVidMode;
import static org.lwjgl.opengl.GL11.glViewport;
import static org.lwjgl.system.MemoryUtil.NULL;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class WindowGL extends Window {

    @Override
    public void up()
    {
        // Параметры в дефолт
        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE); // hidden
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE); // resizable    
        glfwWindowHint(GLFW_DECORATED, GLFW_TRUE);
        
        // Get the resolution
        GLFWVidMode mode = glfwGetVideoMode(glfwGetPrimaryMonitor());

        glfwWindowHint(GLFW_RED_BITS, mode.redBits());
        glfwWindowHint(GLFW_GREEN_BITS, mode.greenBits());
        glfwWindowHint(GLFW_BLUE_BITS, mode.blueBits());
        glfwWindowHint(GLFW_REFRESH_RATE, mode.refreshRate());
        glfwWindowHint(GLFW_SAMPLES, 4);
        
        window = glfwCreateWindow(mode.width() / 2, mode.height() / 2, "Window", NULL, NULL);
        
        if ( window == NULL )
            throw new RuntimeException("Failed to create the window");
        
        sizes[0] = mode.width();
        sizes[1] = mode.height();
        
        aspect = (float) Window.sizes[0] / (float) Window.sizes[1];
        
        glfwMakeContextCurrent(window);

        glfwSetFramebufferSizeCallback(window, (win, ww, hh) -> {
            Window.sizes[0] = ww;
            Window.sizes[1] = hh;
            
            aspect = (float) Window.sizes[0] / (float) Window.sizes[1];
        });
        // Make the window visible
        glfwShowWindow(window);
    }
    
    @Override
    public void update()
    {
        glViewport(0, 0, Window.sizes[0], Window.sizes[1]);
        
        glfwSwapBuffers(window);
        glfwPollEvents();
    }
    
    @Override
    public void down()
    {
        glfwFreeCallbacks(window);
        glfwDestroyWindow(window);
    }
    
    @Override
    public boolean isClosed() {
        return glfwWindowShouldClose(window);
    }

}
