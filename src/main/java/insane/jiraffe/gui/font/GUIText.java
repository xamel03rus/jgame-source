/*
 *
 * Made by Insane
 * JiraffeEngine Software
 * 
 */
package insane.jiraffe.gui.font;

import insane.jiraffe.basic.Resource;
import insane.jiraffe.gui.GUIObject;
import insane.jiraffe.helpers.Console;
import org.joml.Vector2f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class GUIText extends GUIObject {
    
    /**
     * String text
     */
    String text = "";
    
    /**
     * Text size
     */
    int size = 14;
    
    public GUIText(String t) throws Exception
    {
        text = t;
        
        GUIFont font = (GUIFont) Resource.getInstance().getFontBank().getByName("consolas");
        
        this.onClickEvent = () -> {
          Console.log("lol");  
        };
        
        this.transform.position = new Vector2f(0f,0f);
        this.transform.scale = new Vector2f(1f,1f);
        
        setTexture(font.texture);
        
        char[] chs = text.toCharArray();
        
        Character ch = font.getCharacters().get((int)chs[0]);
        
        float[] coords = new float[]{
            (float)ch.x / 512,(float) ch.y / 512,
            (float)ch.x / 512,(float)(ch.y + ch.height) / 512,
            (float)(ch.x + ch.width) / 512, (float)ch.y / 512,
            (float)(ch.x + ch.width) / 512, (float)(ch.y + ch.height) / 512,
        };
        
        setTextureCoords(coords);
    }
    public GUIText(String t, int s)
    {
        text = t;
        size = s;
    }
    
    //getters
    public String getText()
    {
        return text;
    }
    public int getSize()
    {
        return size;
    }
    
    //setters
    public void setText(String t)
    {
        text = t;
    }
    public void setSize(int s)
    {
        size = s;
    }
    
}
