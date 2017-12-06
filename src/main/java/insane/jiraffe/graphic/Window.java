/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic;

import insane.jiraffe.basic.interfaces.Variable;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public abstract class Window implements Variable{
    
    /**
     * обработчик окна
    */ 
    protected long window;
    
    /**
     * width[0] , height[1]
     */
    public static int sizes[] = new int [2];

    /**
     * window aspect
     */
    protected float aspect;
    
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
    
    /**
     * Check window is closed
     * @return 
     */
    public abstract boolean isClosed();
    
    /**
     * Return window sizes
     * @return int[] 
     */
    public int[] getSizes()
    {
        return sizes;
    }
    
    /**
     * Return window handle ID
     * @return long 
     */
    public long getID()
    {
        return window;
    }
    
    /**
     * Return aspect of window
     * @return float 
     */
    public float getAspect()
    {
        return aspect;
    }
}
