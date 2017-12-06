/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.gui;

import insane.jiraffe.graphic.TextureLoader;
import insane.jiraffe.graphic.opengl.TextureGL;
import insane.jiraffe.helpers.Console;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class GUIPanel extends GUIObject {

    @Override
    public void onClick() {
        Console.log("click");
        
        TextureLoader textureloader = null;
        TextureGL texture = new TextureGL();
        
        try {
            textureloader = TextureLoader.loadFromPNG("/textures/gui_panel_click.png");
            texture.load(textureloader.getBuffer(), textureloader.getWidth(), textureloader.getHeight());
            
            this.setTexture(texture);
            
        } catch (IOException ex) {
            Logger.getLogger(GUIPanel.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    

    
}
