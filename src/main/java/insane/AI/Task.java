/*
 *
 * Made by Insane
 * JiraffeEngine Software
 * 
 */
package insane.AI;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public abstract class Task {
    
    int priority;
    
    public abstract void complete();
    
    public abstract boolean check();
    
}
