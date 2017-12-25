/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic;

import insane.jiraffe.graphic.texture.Texture;
import org.joml.Vector4f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class Material {

    private static final Vector4f DEFAULT_COLOUR = new Vector4f(0.6f, 0.6f, 0.6f, 0.6f);

    private Vector4f color = DEFAULT_COLOUR;
    private float shineDamper = 100f;
    private float reflectivity = 1f;

    private Texture texture = null;

    public boolean isTextured() {
        return this.texture != null;
    }

    public Texture getTexture() {
        return texture;
    }

    public void setTexture(Texture texture) {
        this.texture = texture;
    }

    public float getShineDamper() {
        return shineDamper;
    }
    
    public float getReflectivity()
    {
        return reflectivity;
    }
    
    public Vector4f getColor()
    {
        return color;
    }
    
}