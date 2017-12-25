/*
 *
 * Made by Insane
 * JiraffeEngine Software
 * 
 */
package insane.jiraffe.gui.font;

import insane.jiraffe.basic.interfaces.Simple;
import insane.jiraffe.graphic.texture.Texture;
import java.util.HashMap;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class GUIFont extends Simple {
    
    /**
     * String name
     */
    String name;
    
    /**
     * int size
     */
    int size;
    
    /**
     * Texture texture
     */
    Texture texture;
    
    HashMap<Integer,Character> characters = new HashMap<>();
    
    // getters
    public int getSize()
    {
        return size;
    }
    public Texture getTexture()
    {
        return texture;
    }
    public HashMap<Integer,Character> getCharacters()
    {
        return characters;
    }
    
    // setters
    public void setSize(int s)
    {
        size = s;
    }
    public void setTexture(Texture t)
    {
        texture = t;
    }
    
    public void addCharacter(Character ch)
    {
        characters.put(ch.id, ch);
    }
    
}
