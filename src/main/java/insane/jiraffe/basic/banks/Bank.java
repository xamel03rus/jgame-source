/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic.banks;

import insane.jiraffe.basic.interfaces.Simple;
import java.util.HashMap;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public abstract class Bank {
    
    /**
     * resource path prefix
     */
    protected String pathPrefix = "";
    
    /**
     * map of elements
     */
    HashMap<String,Simple> elements = new HashMap<>();
    
    public Bank(String prefix)
    {
        pathPrefix = prefix;
    }
    
    public Simple getByName(String name)
    {
        load(name);
        
        return elements.get(name);
    }
    
    public boolean in(String name)
    {
        return elements.containsKey(name);
    }
    
    public abstract void load(String name);
    
}
