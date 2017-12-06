/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.gui;

import insane.jiraffe.basic.Resource;
import insane.jiraffe.graphic.Texture;
import insane.jiraffe.helpers.Console;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class GUIPanel extends GUIObject {

    @Override
    public void onClick() {
        Console.log("click");
        
        this.setTexture((Texture)Resource.getInstance().getTextureBank().getByName("gui_panel_click.png"));
        
    }
    

    
}
