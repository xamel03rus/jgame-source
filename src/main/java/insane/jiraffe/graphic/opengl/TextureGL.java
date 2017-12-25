/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic.opengl;

import insane.jiraffe.graphic.texture.Texture;
import java.nio.ByteBuffer;
import static org.lwjgl.opengl.ARBFramebufferObject.glGenerateMipmap;
import static org.lwjgl.opengl.GL11.GL_RGBA;
import static org.lwjgl.opengl.GL11.GL_TEXTURE_2D;
import static org.lwjgl.opengl.GL11.GL_UNPACK_ALIGNMENT;
import static org.lwjgl.opengl.GL11.GL_UNSIGNED_BYTE;
import static org.lwjgl.opengl.GL11.glBindTexture;
import static org.lwjgl.opengl.GL11.glDeleteTextures;
import static org.lwjgl.opengl.GL11.glGenTextures;
import static org.lwjgl.opengl.GL11.glPixelStorei;
import static org.lwjgl.opengl.GL11.glTexImage2D;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class TextureGL extends Texture {
    
    @Override
    public void create()
    {
        id = glGenTextures();
    }
    
    @Override
    public void delete()
    {
        glDeleteTextures(id);
    }

    @Override
    public void load(ByteBuffer buf, int width, int height) {
        
        create();

        bind();

        glPixelStorei(GL_UNPACK_ALIGNMENT, 1);

        // Загрузка тектуры в память
        glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA, width, height, 0,
                GL_RGBA, GL_UNSIGNED_BYTE, buf);
        // Scale текстуры
        glGenerateMipmap(GL_TEXTURE_2D);
    }

    @Override
    public void bind() {
        glBindTexture(GL_TEXTURE_2D, id);
    }

    @Override
    public void unbind() {
        glBindTexture(GL_TEXTURE_2D, 0);
    }
    
}
