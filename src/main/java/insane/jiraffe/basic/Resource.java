/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;

import insane.jiraffe.basic.banks.FontBank;
import insane.jiraffe.basic.banks.MeshBank;
import insane.jiraffe.basic.banks.TextureBank;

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
    
    /**
     * Bank of Texture object
     */
    TextureBank textureBank = new TextureBank();
    
    /**
     * 
     * Bank of Font object
     */
    FontBank fontBank = new FontBank();
    
    public static Resource getInstance()
    {
        return INSTANCE;
    }
    
    public MeshBank getMeshBank()
    {
        return meshbank;
    }
    
    public TextureBank getTextureBank()
    {
        return textureBank;
    }
    
    public FontBank getFontBank()
    {
        return fontBank;
    }
    
}
