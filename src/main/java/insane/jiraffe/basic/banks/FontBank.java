/*
 *
 * Made by Insane
 * JiraffeEngine Software
 * 
 */
package insane.jiraffe.basic.banks;

import de.matthiasmann.twl.utils.PNGDecoder;
import insane.jiraffe.basic.controllers.GraphicController;
import insane.jiraffe.graphic.texture.Texture;
import insane.jiraffe.gui.font.GUIFont;
import insane.jiraffe.gui.font.Character;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import static java.lang.Integer.parseInt;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class FontBank extends Bank {

    public FontBank()
    {
        super("/fonts/");
    }
    
    @Override
    public void load(String name) {
        
        PNGDecoder decoder;
        GUIFont font = new GUIFont();
        font.setName(name);
        
        try {
            decoder = new PNGDecoder(name.getClass().getResourceAsStream(pathPrefix + name + ".png"));
            
            ByteBuffer buffer = ByteBuffer.allocateDirect(4*decoder.getWidth()*decoder.getHeight());
            decoder.decode(buffer, decoder.getWidth()*4, PNGDecoder.Format.RGBA);
            buffer.flip();
            
            Texture texture = GraphicController.getInstance().getGL().createTexture();
            texture.load(buffer, decoder.getWidth(), decoder.getHeight());
            
            font.setTexture(texture);
            
        } catch (IOException ex) {
            Logger.getLogger(TextureBank.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        InputStreamReader reader = new InputStreamReader(this.getClass().getResourceAsStream(pathPrefix + name + ".fnt"));
        
        try(BufferedReader buf = new BufferedReader(reader))
        {
            String line;

            while((line = buf.readLine()) != null)
            {
                String[] tokens = line.split("\\s+");

                switch (tokens[0]) {
                    case "char":
                        
                        Character ch = new Character();
                        
                        String[] id_token = tokens[1].split("=");
                        ch.id = parseInt(id_token[1]);
                        String[] x_token = tokens[2].split("=");
                        ch.x = parseInt(x_token[1]);
                        String[] y_token = tokens[3].split("=");
                        ch.y = parseInt(y_token[1]);
                        String[] xoffset = tokens[4].split("=");
                        ch.xoffset = parseInt(xoffset[1]);
                        String[] yoffset = tokens[5].split("=");
                        ch.yoffset = parseInt(yoffset[1]);
                        String[] width = tokens[6].split("=");
                        ch.width = parseInt(width[1]);
                        String[] height = tokens[7].split("=");
                        ch.height = parseInt(height[1]);
                        String[] advanse = tokens[8].split("=");
                        ch.xadvance = parseInt(advanse[1]);
                        
                        font.addCharacter(ch);
                        
                        break;
                    
                    default:
                        // Ignore other lines
                        break;
                }
            }
        } catch (IOException ex) {
            Logger.getLogger(FontBank.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        elements.put(name, font);
    }

}
