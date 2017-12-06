/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.graphic;

import java.util.HashMap;
import java.util.Map;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public abstract class Shader {
    
    protected int programId;
    protected int vertexShader;
    protected int geometryShader;
    protected int fragmentShader;
    
    protected Map<String, Integer> uniforms = new HashMap<>();
    
    public abstract void create();
    
    public abstract void delete();
    
    public abstract void createVertexShader(String code) throws Exception;

    public abstract void createFragmentShader(String code) throws Exception;
    
    public abstract void createGeometryShader(String code) throws Exception;
    
    public abstract int createShader(int shaderType,String code) throws Exception;
    
    public abstract void link() throws Exception;
    
    public abstract void bind();

    public abstract void unbind();
    
    public abstract void createUniform(String uniformName) throws Exception;
    
    public abstract void setUniform(String uniformName, Matrix4f value);
    
    public abstract void setUniform(String uniformName, int value);
    
    public abstract void setUniform(String uniformName, float value);
    
    public abstract void setUniform(String uniformName, Vector3f value);

    public abstract void setUniform(String uniformName, Vector4f value);
    
    public void createMaterialUniform(String uniformName) throws Exception {
        createUniform(uniformName + ".shineDamper");
        createUniform(uniformName + ".reflectivity");
        createUniform(uniformName + ".color");
        createUniform(uniformName + ".hasTexture");
    }

    public void setUniform(String uniformName, Material material) {
        setUniform(uniformName + ".shineDamper", material.getShineDamper());
        setUniform(uniformName + ".reflectivity", material.getReflectivity());
        setUniform(uniformName + ".color", material.getColor());
        setUniform(uniformName + ".hasTexture", material.isTextured() ? 1 : 0);
    }
    
}

