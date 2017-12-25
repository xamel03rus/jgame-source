/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic.banks;

import de.matthiasmann.twl.utils.PNGDecoder;
import insane.jiraffe.basic.controllers.GraphicController;
import insane.jiraffe.graphic.texture.Texture;
import insane.jiraffe.gui.font.GUIFont;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class TextureBank extends Bank {

    public TextureBank()
    {
        super("/textures/");
    }
    
    @Override
    public void load(String name) {
        
        PNGDecoder decoder;
        try {
            decoder = new PNGDecoder(name.getClass().getResourceAsStream(pathPrefix + name));
            
            ByteBuffer buffer = ByteBuffer.allocateDirect(4*decoder.getWidth()*decoder.getHeight());
            decoder.decode(buffer, decoder.getWidth()*4, PNGDecoder.Format.RGBA);
            buffer.flip();
            
            Texture texture = GraphicController.getInstance().getGL().createTexture();
            texture.load(buffer, decoder.getWidth(), decoder.getHeight());
            
            elements.put(name, texture);
            
        } catch (IOException ex) {
            Logger.getLogger(TextureBank.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
}
