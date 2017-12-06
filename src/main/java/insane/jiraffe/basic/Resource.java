/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public enum Resource {
    
    INSTANCE;
    
    /**
     * Bank of Mesh object
     */
    MeshBank meshbank = new MeshBank();
    
    public static Resource getInstance()
    {
        return INSTANCE;
    }
    
    
    
}
