/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.gui;

import insane.jiraffe.basic.interfaces.Event;
import insane.jiraffe.basic.interfaces.Simple;
import insane.jiraffe.geometry.Space;
import insane.jiraffe.geometry.Transform2D;
import insane.jiraffe.graphic.texture.Texture;
import java.util.HashMap;
import org.joml.Matrix4f;
import org.joml.Vector4f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public abstract class GUIObject extends Simple {
    
    /**
     * Transform transform
     */
    public Transform2D transform = new Transform2D();
    
    /**
     * int VAO
     */
    private int vao;
    
    /**
     * int VBO
     */
    private int vertex;
    
    /**
     * int VBO texture
     */
    private int textureVBO;
    
    /**
     * float[] positions of element
     */
    float[] positions = new float[]{-1,1, -1,-1, 1,1, 1,-1,};
    
    /**
     * float[] textureCoords of element
     */
    float[] textureCoords = new float[] {0,0, 0,1, 1,0, 1,1};
    
    /**
     * child GUI elements
     */
    HashMap<String, GUIObject> objects = new HashMap<>();
    
    /**
     * parent GUI element
     */
    GUIObject parent = null;
    
    /**
     * Texture of object
     */
    Texture texture;
    
    public Event onClickEvent;
    public Event onHoverEvent;
    public Event onHoverOutEvent;
    
    public boolean isHover = false;
    public boolean isHoverOut = false;
    public boolean isClick = false;
    
    //getters
    public int getVao()
    {
        return vao;
    }
    public int getVboPositions()
    {
        return vertex;
    }
    public int getVboTextureCoords()
    {
        return textureVBO;
    }
    public float[] getPositions()
    {
        return positions;
    }
    public float[] getTextureCoords()
    {
        return textureCoords;
    }
    public Texture getTexture()
    {
        return texture;
    }
    public GUIObject getParent()
    {
        return parent;
    }
    
    //setters
    public void setVao(int id)
    {
        vao = id;
    }
    public void setVboPositions(int id)
    {
        vertex = id;
    }
    public void setVboTextureCoords(int id)
    {
        textureVBO = id;
    }
    public void setPositions(float[] pos)
    {
        positions = pos;
    }
    public void setTextureCoords(float[] coords)
    {
        textureCoords = coords;
    }
    public void setTexture(Texture t)
    {
        texture = t;
    }
    public void setParent(GUIObject p)
    {
        parent = p;
    }
    
    public HashMap<String,GUIObject> getChilds()
    {
        return objects;
    }
    public GUIObject getByName(String name)
    {
        return objects.get(name);
    }
    /**
     * attach child element to panel
     * @param object 
     */
    public void attach(GUIObject object)
    {
        object.setParent(this);
        objects.put(object.getName(),object);
    };
    
    /**
     * detach child element
     * @param name 
     */
    public void detach(String name)
    {
        objects.remove(name);
    };
    
    /**
     * check if point(x,y) placed in element
     * @param x, x - position 
     * @param y, y - position
     * @return boolean
     */
    public boolean in(float x, float y)
    {
        Space.getInstance().setGUISpace(this);
        Matrix4f space = new Matrix4f(Space.getInstance().getGUISpace());
        
        Vector4f min = space.transform(new Vector4f(-1,-1,0,1));
        Vector4f max = space.transform(new Vector4f(1,1,0,1));
        
        return (x >= min.x && x <= max.x && y >= min.y && y <= max.y);
    }
    
    public void onClick() {
        
        if(!isClick && onClickEvent != null)
        {
            isClick = true;
            onClickEvent.bind();
        }
    }
    public void onHover() {
        if(!isHover && onHoverEvent != null)
        {
            isHover = true;
            onHoverEvent.bind();
        }
    }
    public void onHoverOut() {
        if(!isHover && onHoverOutEvent != null)
        {
            isHoverOut = true;
            onHoverOutEvent.bind();
        }
    }
    
}
