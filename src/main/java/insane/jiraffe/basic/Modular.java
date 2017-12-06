/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;

import insane.jiraffe.basic.interfaces.Simple;
import insane.jiraffe.basic.interfaces.Variable;
import java.util.ArrayList;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public abstract class Modular extends Simple implements Variable {
    
    ArrayList<Component> components = new ArrayList<>();
    
    public void addComponent(Component component)
    {
        components.add(component);
    }
    
    @Override
    public void firstUpdate() {
        for(Component component : components)
            component.update();
    }

    @Override
    public void update() {
        firstUpdate();
                
        lastUpdate();  
    }

    @Override
    public void lastUpdate() {
        
    }

    @Override
    public void up() {
        for(Component component : components)
            component.up();
    }

    @Override
    public void down() {
        for(Component component : components)
            component.down();
    }
   
}
