/*
 *
 * Made by Insane
 * JiraffeEngine Software
 * 
 */
package insane.jiraffe.basic.controllers;

import insane.jiraffe.graphic.GLibrary;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public enum GraphicController {
    
    INSTANCE;
    
    GLibrary gl;
    
    public static GraphicController getInstance()
    {
        return INSTANCE;
    }
    
    public void setGL(GLibrary g)
    {
        gl = g;
    }
    
    public GLibrary getGL()
    {
        return gl;
    }
    
}
