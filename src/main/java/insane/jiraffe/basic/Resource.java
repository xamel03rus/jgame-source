/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;

import insane.jiraffe.graphic.GraphicLibrary;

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
     * GraphicLibrary object
     */
    GraphicLibrary gl;
    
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
    
    public void setGraphic(GraphicLibrary gl)
    {
        textureBank.setGraphicLibrary(gl);
    }
    
}
