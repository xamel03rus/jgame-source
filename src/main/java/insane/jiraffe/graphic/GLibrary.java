/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic;

import insane.jiraffe.graphic.texture.Texture;
import insane.jiraffe.basic.interfaces.Variable;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public abstract class GLibrary implements Variable {
    
    /**
     * Window manager class
     */
    public Window window;

    /**
     * Render class
     */
    public Render render;
    
    /**
     * near distance
     */
    protected static final float Z_NEAR = 0.01f;
    /**
     * far distance
     */
    protected static final float Z_FAR = 1000.f;
    
    abstract public Shader createShader();
    
    abstract public Texture createTexture();

    abstract public void clearBuffers();
    
    abstract public void clear();
    
    abstract public void setVertexMode(int mode);
    
}
