/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic.interfaces;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public interface Variable {
    
    /**
     * update first model
     */
    public void firstUpdate();
    
    /**
     * update model
     */
    public void update();
    
    /**
     * update last model
     */
    public void lastUpdate();
    
    /**
     * up your mechanic
     */
    public void up();
    
    /**
     * down your mechanic
     */
    public void down();
    
}
