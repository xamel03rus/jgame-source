/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic.controllers;

import insane.jiraffe.basic.Storage;
import insane.jiraffe.graphic.Shader;
import java.util.HashMap;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public enum ShaderController {
    
    INSTANCE;
    
    HashMap<String,Shader> shaders = new HashMap<>();

    public static ShaderController getInstance()
    {
        return INSTANCE;
    }
    
    public void createMain(Shader s) throws Exception {
        
        s.create();
        s.createVertexShader(Storage.getInstance().loadResource("/shaders/mainVertex.vs"));
        s.createFragmentShader(Storage.getInstance().loadResource("/shaders/mainFragment.fs"));
        s.link();

        s.createUniform("projectionSpace");
        s.createUniform("viewSpace");
        s.createUniform("modelSpace");
        s.createUniform("sampler");
        s.createUniform("selectedInstance");
        s.createUniform("lightPosition");
        s.createUniform("lightColor");
        s.createMaterialUniform("material");
        
        shaders.put("Main",s);
    }
    
    public void createNormal(Shader s) throws Exception {
        
        s.create();
        s.createVertexShader(Storage.getInstance().loadResource("/shaders/normalVertex.vs"));
        s.createFragmentShader(Storage.getInstance().loadResource("/shaders/normalFragment.fs"));
        s.createGeometryShader(Storage.getInstance().loadResource("/shaders/normalGeometry.gs"));
        s.link();
        
        s.createUniform("projectionSpace");
        s.createUniform("viewSpace");
        s.createUniform("modelSpace");
        
        shaders.put("Normal", s);
    }
    
    public void createGUI(Shader s) throws Exception {
        
        s.create();
        s.createVertexShader(Storage.getInstance().loadResource("/shaders/guiVertex.vs"));
        s.createFragmentShader(Storage.getInstance().loadResource("/shaders/guiFragment.fs"));
        s.link();
        
        s.createUniform("sampler");
        s.createUniform("GUISpace");
        
        shaders.put("GUI", s);
    }
    
    public void createCollision(Shader s) throws Exception {
        
        s.create();
        s.createVertexShader(Storage.getInstance().loadResource("/shaders/collideVertex.vs"));
        s.createFragmentShader(Storage.getInstance().loadResource("/shaders/collideFragment.fs"));
        s.link();
        
        s.createUniform("projectionSpace");
        s.createUniform("viewSpace");
        s.createUniform("modelSpace");
        
        shaders.put("Collide", s);
    }
    
    public Shader getByName(String name)
    {
        return shaders.get(name);
    }

}
