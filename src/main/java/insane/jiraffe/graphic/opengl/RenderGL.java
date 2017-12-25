/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic.opengl;

import insane.jiraffe.basic.GameObject;
import insane.jiraffe.geometry.CollisionBox;
import insane.jiraffe.geometry.Terrain;
import insane.jiraffe.geometry.Terrain.Chunk;
import insane.jiraffe.helpers.Buffer;
import insane.jiraffe.graphic.Render;
import insane.jiraffe.graphic.texture.Texture;
import insane.jiraffe.gui.GUIObject;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import static org.lwjgl.opengl.ARBVertexArrayObject.glBindVertexArray;
import static org.lwjgl.opengl.ARBVertexArrayObject.glGenVertexArrays;
import static org.lwjgl.opengl.GL11.GL_BLEND;
import static org.lwjgl.opengl.GL11.GL_DEPTH_TEST;
import static org.lwjgl.opengl.GL11.GL_FLOAT;
import static org.lwjgl.opengl.GL11.GL_ONE_MINUS_SRC_ALPHA;
import static org.lwjgl.opengl.GL11.GL_SRC_ALPHA;
import static org.lwjgl.opengl.GL11.GL_TEXTURE_2D;
import static org.lwjgl.opengl.GL11.GL_TRIANGLES;
import static org.lwjgl.opengl.GL11.GL_TRIANGLE_STRIP;
import static org.lwjgl.opengl.GL11.GL_UNSIGNED_INT;
import static org.lwjgl.opengl.GL11.glBindTexture;
import static org.lwjgl.opengl.GL11.glBlendFunc;
import static org.lwjgl.opengl.GL11.glDisable;
import static org.lwjgl.opengl.GL11.glDrawArrays;
import static org.lwjgl.opengl.GL11.glDrawElements;
import static org.lwjgl.opengl.GL11.glEnable;
import static org.lwjgl.opengl.GL13.GL_TEXTURE0;
import static org.lwjgl.opengl.GL13.glActiveTexture;
import static org.lwjgl.opengl.GL15.GL_ARRAY_BUFFER;
import static org.lwjgl.opengl.GL15.GL_ELEMENT_ARRAY_BUFFER;
import static org.lwjgl.opengl.GL15.GL_STATIC_DRAW;
import static org.lwjgl.opengl.GL15.glBindBuffer;
import static org.lwjgl.opengl.GL15.glBufferData;
import static org.lwjgl.opengl.GL15.glGenBuffers;
import static org.lwjgl.opengl.GL20.glDisableVertexAttribArray;
import static org.lwjgl.opengl.GL20.glEnableVertexAttribArray;
import static org.lwjgl.opengl.GL20.glVertexAttribPointer;
import org.lwjgl.system.MemoryUtil;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class RenderGL extends Render {

    @Override
    public void enableBlend()
    {
        glEnable(GL_BLEND);
        glBlendFunc(GL_SRC_ALPHA,GL_ONE_MINUS_SRC_ALPHA);
    }
    
    @Override
    public void enableDepth() {
        glEnable(GL_DEPTH_TEST);
    }
    
    @Override
    public void disableBlend()
    {
        glDisable(GL_BLEND);
    }

    @Override
    public void disableDepth() {
        glDisable(GL_DEPTH_TEST);
    }
    
    @Override
    public void initVao(GameObject object) {
        FloatBuffer vertexes = Buffer.makeBuffer(object.getMesh().getVertices());
        FloatBuffer normals = Buffer.makeBuffer(object.getMesh().getNormals());
        IntBuffer indices = Buffer.makeBuffer(object.getMesh().getIndexes());
        FloatBuffer textCoord = Buffer.makeBuffer(object.getMesh().getTextureCoord());
            
        try {

            object.getMesh().setVao(glGenVertexArrays());
            glBindVertexArray(object.getMesh().getVao());

            // vertices VBO
            object.getMesh().setVboVertices(glGenBuffers());
            glBindBuffer(GL_ARRAY_BUFFER, object.getMesh().getVboVertices());
            glBufferData(GL_ARRAY_BUFFER, vertexes, GL_STATIC_DRAW);
            glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);

            // textureCoord VBO
            object.getMesh().setVboTextureCoord(glGenBuffers());
            glBindBuffer(GL_ARRAY_BUFFER, object.getMesh().getVboTextureCoord());
            glBufferData(GL_ARRAY_BUFFER, textCoord, GL_STATIC_DRAW);
            glVertexAttribPointer(1, 2, GL_FLOAT, false, 0, 0);

            // normals VBO
            object.getMesh().setVboNormals(glGenBuffers());
            glBindBuffer(GL_ARRAY_BUFFER, object.getMesh().getVboNormals());
            glBufferData(GL_ARRAY_BUFFER, normals, GL_STATIC_DRAW);
            glVertexAttribPointer(2, 3, GL_FLOAT, false, 0, 0);

            // Index VBO
            object.getMesh().setVboIndexes(glGenBuffers());
            glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, object.getMesh().getVboIndexes());
            glBufferData(GL_ELEMENT_ARRAY_BUFFER, indices, GL_STATIC_DRAW);

            glBindBuffer(GL_ARRAY_BUFFER, 0);
            glBindVertexArray(0);
        }
        finally {
            if (vertexes != null) {
                MemoryUtil.memFree(vertexes);
            }
            if (normals != null) {
                MemoryUtil.memFree(normals);
            }
            if (textCoord != null) {
                MemoryUtil.memFree(textCoord);
            }
            if (indices != null) {
                MemoryUtil.memFree(indices);
            }
        }
    }

    @Override
    public void drawVao(GameObject object) {
        
        Texture texture = object.getMesh().getMaterial().getTexture();
        if (texture != null) {
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, texture.getID());
        }

        int count = object.getMesh().getIndexes().length;

        glBindVertexArray(object.getMesh().getVao());
        glEnableVertexAttribArray(0);
        glEnableVertexAttribArray(1);
        glEnableVertexAttribArray(2);
        glDrawElements(GL_TRIANGLES, count, GL_UNSIGNED_INT, 0);
        glDisableVertexAttribArray(0);
        glDisableVertexAttribArray(1);
        glDisableVertexAttribArray(2);
        glBindVertexArray(0);
        glBindTexture(GL_TEXTURE_2D, 0);
        
    }

    @Override
    public void initVao(GUIObject object) {
        
        FloatBuffer vertexes = Buffer.makeBuffer(object.getPositions());
        FloatBuffer textureCoords = Buffer.makeBuffer(object.getTextureCoords());
        
        try {

            object.setVao(glGenVertexArrays());
            glBindVertexArray(object.getVao());

            // vertices VBO
            object.setVboPositions(glGenBuffers());
            glBindBuffer(GL_ARRAY_BUFFER, object.getVboPositions());
            glBufferData(GL_ARRAY_BUFFER, vertexes, GL_STATIC_DRAW);
            glVertexAttribPointer(0, 2, GL_FLOAT, false, 0, 0);

            // textureCoord VBO
            object.setVboTextureCoords(glGenBuffers());
            glBindBuffer(GL_ARRAY_BUFFER, object.getVboTextureCoords());
            glBufferData(GL_ARRAY_BUFFER, textureCoords, GL_STATIC_DRAW);
            glVertexAttribPointer(1, 2, GL_FLOAT, false, 0, 0);
            
            glBindBuffer(GL_ARRAY_BUFFER, 0);
            glBindVertexArray(0);
        }
        finally {
            if (vertexes != null) {
                MemoryUtil.memFree(vertexes);
            }
            if (textureCoords != null)
            {
                MemoryUtil.memFree(textureCoords);
            }
        }
    }

    @Override
    public void drawVao(GUIObject object) {
        
        Texture texture = object.getTexture();
        
        glActiveTexture(GL_TEXTURE0);
        glBindTexture(GL_TEXTURE_2D, texture.getID());

        glBindVertexArray(object.getVao());
        glEnableVertexAttribArray(0);
        glEnableVertexAttribArray(1);
        glDrawArrays(GL_TRIANGLE_STRIP,0,4);
        glDisableVertexAttribArray(0);
        glEnableVertexAttribArray(1);
        glBindVertexArray(0);
        glBindTexture(GL_TEXTURE_2D, 0);
        
    }

    @Override
    public void initVao(CollisionBox box) {
        FloatBuffer vertexes = Buffer.makeBuffer(box.getPositions());
        IntBuffer indices = Buffer.makeBuffer(box.getIndexes());
        
        try {

            box.setVao(glGenVertexArrays());
            glBindVertexArray(box.getVao());

            // vertices VBO
            box.setVertexVBO(glGenBuffers());
            glBindBuffer(GL_ARRAY_BUFFER, box.getVertexVBO());
            glBufferData(GL_ARRAY_BUFFER, vertexes, GL_STATIC_DRAW);
            glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);

            // Index VBO
            box.setIndexVBO(glGenBuffers());
            glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, box.getIndexVBO());
            glBufferData(GL_ELEMENT_ARRAY_BUFFER, indices, GL_STATIC_DRAW);

            glBindBuffer(GL_ARRAY_BUFFER, 0);
            glBindVertexArray(0);
        }
        finally {
            if (vertexes != null) {
                MemoryUtil.memFree(vertexes);
            }
            if (indices != null) {
                MemoryUtil.memFree(indices);
            }
        }
    }

    @Override
    public void drawVao(CollisionBox box) {
        
        int count = box.getIndexes().length;

        glBindVertexArray(box.getVao());
        glEnableVertexAttribArray(0);
        glDrawElements(GL_TRIANGLES, count, GL_UNSIGNED_INT, 0);
        glDisableVertexAttribArray(0);
        glBindVertexArray(0);
    }

    @Override
    public void initVao(Terrain terrain) {
        
        FloatBuffer vertexes = Buffer.makeBuffer(terrain.getMesh().getVertices());
        FloatBuffer normals = Buffer.makeBuffer(terrain.getMesh().getNormals());
        IntBuffer indices = Buffer.makeBuffer(terrain.getMesh().getIndexes());
        FloatBuffer textCoord = Buffer.makeBuffer(terrain.getMesh().getTextureCoord());

        try {

            terrain.getMesh().setVao(glGenVertexArrays());
            glBindVertexArray(terrain.getMesh().getVao());

            // vertices VBO
            terrain.getMesh().setVboVertices(glGenBuffers());
            glBindBuffer(GL_ARRAY_BUFFER, terrain.getMesh().getVboVertices());
            glBufferData(GL_ARRAY_BUFFER, vertexes, GL_STATIC_DRAW);
            glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);

            // textureCoord VBO
            terrain.getMesh().setVboTextureCoord(glGenBuffers());
            glBindBuffer(GL_ARRAY_BUFFER, terrain.getMesh().getVboTextureCoord());
            glBufferData(GL_ARRAY_BUFFER, textCoord, GL_STATIC_DRAW);
            glVertexAttribPointer(1, 2, GL_FLOAT, false, 0, 0);

            // normals VBO
            terrain.getMesh().setVboNormals(glGenBuffers());
            glBindBuffer(GL_ARRAY_BUFFER, terrain.getMesh().getVboNormals());
            glBufferData(GL_ARRAY_BUFFER, normals, GL_STATIC_DRAW);
            glVertexAttribPointer(2, 3, GL_FLOAT, false, 0, 0);

            // Index VBO
            terrain.getMesh().setVboIndexes(glGenBuffers());
            glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, terrain.getMesh().getVboIndexes());
            glBufferData(GL_ELEMENT_ARRAY_BUFFER, indices, GL_STATIC_DRAW);

            glBindBuffer(GL_ARRAY_BUFFER, 0);
            glBindVertexArray(0);
        }
        finally {
            if (vertexes != null) {
                MemoryUtil.memFree(vertexes);
            }
            if (normals != null) {
                MemoryUtil.memFree(normals);
            }
            if (textCoord != null) {
                MemoryUtil.memFree(textCoord);
            }
            if (indices != null) {
                MemoryUtil.memFree(indices);
            }
        }

    }

    @Override
    public void drawVao(Terrain terrain) {

        Texture texture = terrain.getMesh().getMaterial().getTexture();
        if (texture != null) {
            glActiveTexture(GL_TEXTURE0);
            glBindTexture(GL_TEXTURE_2D, texture.getID());
        }

        int count = terrain.getMesh().getIndexes().length;

        glBindVertexArray(terrain.getMesh().getVao());
        glEnableVertexAttribArray(0);
        glEnableVertexAttribArray(1);
        glEnableVertexAttribArray(2);
        glDrawElements(GL_TRIANGLES, count, GL_UNSIGNED_INT, 0);
        glDisableVertexAttribArray(0);
        glDisableVertexAttribArray(1);
        glDisableVertexAttribArray(2);
        glBindVertexArray(0);
        glBindTexture(GL_TEXTURE_2D, 0);

    }

}
