/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic.opengl;

import insane.jiraffe.graphic.GraphicLibrary;
import insane.jiraffe.graphic.Shader;
import insane.jiraffe.graphic.Texture;
import java.util.HashMap;
import static org.lwjgl.glfw.GLFW.glfwInit;
import static org.lwjgl.glfw.GLFW.glfwSetCursorEnterCallback;
import static org.lwjgl.glfw.GLFW.glfwSetCursorPosCallback;
import static org.lwjgl.glfw.GLFW.glfwSetErrorCallback;
import static org.lwjgl.glfw.GLFW.glfwSetKeyCallback;
import static org.lwjgl.glfw.GLFW.glfwSetMouseButtonCallback;
import static org.lwjgl.glfw.GLFW.glfwSwapInterval;
import static org.lwjgl.glfw.GLFW.glfwTerminate;
import org.lwjgl.glfw.GLFWCursorEnterCallback;
import org.lwjgl.glfw.GLFWCursorPosCallback;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWKeyCallbackI;
import org.lwjgl.glfw.GLFWMouseButtonCallback;
import org.lwjgl.opengl.GL;
import static org.lwjgl.opengl.GL11.GL_BACK;
import static org.lwjgl.opengl.GL11.GL_COLOR_BUFFER_BIT;
import static org.lwjgl.opengl.GL11.GL_CULL_FACE;
import static org.lwjgl.opengl.GL11.GL_DEPTH_BUFFER_BIT;
import static org.lwjgl.opengl.GL11.GL_FILL;
import static org.lwjgl.opengl.GL11.GL_FRONT_AND_BACK;
import static org.lwjgl.opengl.GL11.GL_LINE;
import static org.lwjgl.opengl.GL11.GL_POINT;
import static org.lwjgl.opengl.GL11.GL_STENCIL_BUFFER_BIT;
import static org.lwjgl.opengl.GL11.glClear;
import static org.lwjgl.opengl.GL11.glClearColor;
import static org.lwjgl.opengl.GL11.glCullFace;
import static org.lwjgl.opengl.GL11.glEnable;
import static org.lwjgl.opengl.GL11.glPolygonMode;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class OpenGL extends GraphicLibrary{
    
    public int vSync = 1;
    
    private HashMap<Integer,Integer> polygonModes = new HashMap();
    
    public OpenGL()
    {
        window = new WindowGL();
        render = new RenderGL();
    }
    
    @Override
    public Shader createShader()
    {
        return new ShaderGL();
    }
    
    @Override
    public Texture createTexture()
    {
        return new TextureGL();
    }

    @Override
    public void up() {
        polygonModes.put(0, GL_FILL);
        polygonModes.put(1, GL_LINE);
        polygonModes.put(2, GL_POINT);
        
        GLFWErrorCallback.createPrint(System.err).set();
        if ( !glfwInit() )
            throw new IllegalStateException("Unable to initialize GLFW");

        window.up();
                
        glfwSetKeyCallback(window.getID(), (GLFWKeyCallbackI) new KeyboardGL());
        glfwSetCursorPosCallback(window.getID(),(GLFWCursorPosCallback) new MousePositionGL());
        glfwSetCursorEnterCallback(window.getID(),(GLFWCursorEnterCallback) new MouseEnterGL());
        glfwSetMouseButtonCallback(window.getID(),(GLFWMouseButtonCallback) new MouseButtonGL());
        
        GL.createCapabilities();
        render.enableDepth();
        glEnable(GL_CULL_FACE);
        glCullFace(GL_BACK);

        // Enable v-sync
        glfwSwapInterval(vSync);

        setVertexMode(0);
    }
    
    @Override
    public void setVertexMode(int mode)
    {
        glPolygonMode(GL_FRONT_AND_BACK, polygonModes.get(mode));
    }
    
    @Override
    public void down() {
        window.down();
        
        glfwTerminate();
        glfwSetErrorCallback(null).free();
    }

    @Override
    public void clearBuffers()
    {
        glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT | GL_STENCIL_BUFFER_BIT);
    }
    
    @Override
    public void clear()
    {
        glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override
    public void firstUpdate() {
        clearBuffers();
    }

    @Override
    public void update() {
        window.update();
    }

    @Override
    public void lastUpdate() {
        clear();
    }
    
}
