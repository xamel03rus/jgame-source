/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic;

import insane.jiraffe.basic.GameObject;
import insane.jiraffe.basic.interfaces.Variable;
import insane.jiraffe.geometry.CollisionBox;
import insane.jiraffe.geometry.Terrain;
import insane.jiraffe.gui.GUIObject;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public abstract class Render implements Variable {
    
    public Vector3f ambientLight = new Vector3f(0.7f, 0.7f, 0.7f);
    
    public float specularPower = 0.3f;

    @Override
    public void firstUpdate() {

    }

    @Override
    public void update() {
        
    }

    @Override
    public void lastUpdate() {
        
    }

    @Override
    public void up() {
        
    }

    @Override
    public void down() {
        
    }
    
    public abstract void enableBlend();
    
    public abstract void enableDepth();
    
    public abstract void disableBlend();
    
    public abstract void disableDepth();
    
    public abstract void initVao(GameObject object);
    
    public abstract void drawVao(GameObject object);
    
    public abstract void initVao(Terrain terrain);
    
    public abstract void drawVao(Terrain terrain);
    
    public abstract void initVao(CollisionBox box);
    
    public abstract void drawVao(CollisionBox box);
    
    public abstract void initVao(GUIObject object);
    
    public abstract void drawVao(GUIObject object);
    
}
