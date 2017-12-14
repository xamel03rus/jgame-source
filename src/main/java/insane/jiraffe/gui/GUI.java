/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.gui;

import insane.jiraffe.geometry.Space;
import insane.jiraffe.graphic.Render;
import insane.jiraffe.graphic.ShaderController;
import insane.jiraffe.helpers.Console;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public enum GUI {
    
    INSTANCE;
    
    Render render;
    
    HashMap<String,GUIObject> elements = new HashMap<>();
    
    GUIObject active = null;
    GUIObject hover = null;
    
    public static GUI getInstance()
    {
        return INSTANCE;
    }
    
    public void setRender(Render r)
    {
        render = r;
    }
    
    public void attach(GUIObject object)
    {
        elements.put(object.getName(),object);
    }
    
    public void detach(GUIObject object)
    {
        elements.remove(object.getName());
    }
    
    public void init()
    {
        elements.entrySet().forEach((entity) -> {
            initObject(entity.getValue());
        });
    }
    
    public void initObject(GUIObject object)
    {
        render.initVao(object);
        
        object.getChilds().entrySet().forEach((entity) -> {
            initObject(entity.getValue());
        });
    }
    
    public void render()
    {
        ShaderController.getInstance().getByName("GUI").bind();
        render.enableBlend();
        render.disableDepth();
        
        elements.entrySet().forEach((entity) -> {
            renderObject(entity.getValue());
        });
        
        render.disableBlend();
        render.enableDepth();
        ShaderController.getInstance().getByName("GUI").unbind();
    }
    
    public void renderObject(GUIObject object)
    {
        Space.getInstance().setGUISpace(object);
        ShaderController.getInstance().getByName("GUI").setUniform("GUISpace", Space.getInstance().getGUISpace());
        
        render.drawVao(object);
        
        object.getChilds().entrySet().forEach((entity) -> {
            renderObject(entity.getValue());
        });
    }
    
    public void update()
    {
        
    }
    
    public void click(float x, float y)
    {
        active = null;
        
        elements.entrySet().forEach((entity) -> {
            clickOnObject(entity.getValue(),x,y);
        });

        if(active != null)
            active.onClick();
    }
    
    public void clickOnObject(GUIObject object,float x, float y)
    {
        if(object.in(x, y))
            active = object;
        
        object.getChilds().entrySet().forEach((entity) -> {
            
            if(entity.getValue().in(x, y))
                active = entity.getValue();
            
            clickOnObject(entity.getValue(),x,y);
            
        });
    }
    
    public void hover(float x, float y)
    {
        hover = null;
        
        elements.entrySet().forEach((entity) -> {
            hoverOnObject(entity.getValue(),x,y);
        });
        
        if(hover != null)
            hover.onHover();
    }
    
    public void hoverOnObject(GUIObject object, float x, float y)
    {
        if(object.in(x, y))
            hover = object;
        
        object.getChilds().entrySet().forEach((entity) -> {
            
            if(object.in(x, y))
                hover = object;
            
            hoverOnObject(entity.getValue(), x, y);
        });
    }
    
}