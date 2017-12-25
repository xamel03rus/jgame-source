/*
 *
 * Made by Insane
 * JiraffeEngine Software
 * 
 */
package insane.jiraffe.gui.templates.configs;

import insane.jiraffe.basic.Resource;
import insane.jiraffe.basic.controllers.GraphicController;
import insane.jiraffe.graphic.GLibrary;
import insane.jiraffe.graphic.Render;
import insane.jiraffe.graphic.texture.Texture;
import insane.jiraffe.gui.GUIButton;
import insane.jiraffe.gui.GUIPanel;
import insane.jiraffe.helpers.Console;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.joml.Vector2f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class mainConfigPanel extends GUIPanel {

    int mode = 0;
    
    @Override
    public void build() {
        
        GUIButton button;
        try {
            button = new GUIButton("");
            button.transform.position = new Vector2f(0.65f,0.85f);
            button.transform.scale = new Vector2f(0.1f,0.1f);
            button.setTexture((Texture) Resource.getInstance().getTextureBank().getByName("gui_button.png"));
            button.onClickEvent = () -> {

                if(mode == 0)
                    mode = 1;
                else
                    mode = 0;

                GraphicController.getInstance().getGL().setVertexMode(mode);
            };
            button.onHoverEvent = () -> {
                System.out.println("button hover");
                button.setTexture((Texture) Resource.getInstance().getTextureBank().getByName("gui_button_hover.png"));
            };
            button.onHoverOutEvent = () -> {
                Console.log("button hover out");
                button.setTexture((Texture) Resource.getInstance().getTextureBank().getByName("gui_button.png"));
            };

            attach(button);
        } catch (Exception ex) {
            Logger.getLogger(mainConfigPanel.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
