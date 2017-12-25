/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic.texture;

import insane.jiraffe.basic.interfaces.Simple;
import insane.jiraffe.basic.interfaces.Variable;
import java.nio.ByteBuffer;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
abstract public class Texture extends Simple {

    protected int id;
    
    // getters
    public int getID()
    {
        return id;
    }
    
    public abstract void create();
    
    public abstract void delete();
    
    public abstract void bind();
    
    public abstract void unbind();
    
    public abstract void load(ByteBuffer buf, int width, int height);

}
