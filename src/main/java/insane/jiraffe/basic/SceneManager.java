/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;

import insane.jiraffe.geometry.Space;
import insane.jiraffe.graphic.Render;
import insane.jiraffe.graphic.ShaderController;
import insane.jiraffe.graphic.Window;
import insane.jiraffe.helpers.Console;
import java.util.ArrayList;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class SceneManager {

    /**
     * Scene object
     */
    private Scene currentScene;
    
    /**
     * Render object;
     */
    private Render render;
    
    /**
     * Window window
     */
    Window window;
    
    /**
     * Arraylist scenes
     */
    private ArrayList scenes = new ArrayList();
    
    public SceneManager(Render r,Window win) {
        render = r;
        window = win;
    }
    
    public void addScene()
    {
        Scene s = new Scene();
        s.addCamera();
        s.setCurrentCamera(s.getCameras().get(0));
        scenes.add(s);
    }
    
    public void setCurrentScene(Scene s)
    {
        currentScene = s;
    }
    
    public Scene getCurrentScene()
    {
        return currentScene;
    }
    
    public ArrayList getScenesList()
    {
        return scenes;
    }
    
    public void init()
    {
        render.initVao(currentScene.getTerrain());
        
        for(GameObject object : currentScene.getObjects())
            render.initVao(object);
    }
    
    public void render()
    {
        ShaderController.getInstance().getByName("Main").bind();
        
        currentScene.update();
        
        Space.getInstance().setProjectionSpace(currentScene.getCurrentCamera().FOV, window.getAspect(), 0.001f, 1000f);
        Space.getInstance().setViewSpace(currentScene.getCurrentCamera());
        
        ShaderController.getInstance().getByName("Main").setUniform("lightPosition", currentScene.light.transform.position);
        ShaderController.getInstance().getByName("Main").setUniform("lightColor", currentScene.light.getColor());
        
        ShaderController.getInstance().getByName("Main").setUniform("sampler", 0);
        ShaderController.getInstance().getByName("Main").setUniform("material", currentScene.getTerrain().getMesh().getMaterial());
        Space.getInstance().setModelSpace(currentScene.getTerrain());

        ShaderController.getInstance().getByName("Main").setUniform("selectedInstance", 0f);
        
        render.drawVao(currentScene.getTerrain());
        
        for(GameObject object : currentScene.getObjects())
        {
            if(object.selected)
                ShaderController.getInstance().getByName("Main").setUniform("selectedInstance", 1f);
            else
                ShaderController.getInstance().getByName("Main").setUniform("selectedInstance", 0f);

            ShaderController.getInstance().getByName("Main").setUniform("material", object.getMesh().getMaterial());
            Space.getInstance().setModelSpace(object);
            
            ShaderController.getInstance().getByName("Main").setUniform("viewSpace", Space.getInstance().getViewSpace());
            ShaderController.getInstance().getByName("Main").setUniform("projectionSpace", Space.getInstance().getProjectionSpace());
            ShaderController.getInstance().getByName("Main").setUniform("modelSpace", Space.getInstance().getModelSpace());
            
            render.drawVao(object);
        }

        ShaderController.getInstance().getByName("Main").unbind();
    }
    
    public void renderNormals()
    {
        ShaderController.getInstance().getByName("Normal").bind();
        
        Space.getInstance().setProjectionSpace(currentScene.getCurrentCamera().FOV, window.getAspect(), 0.001f, 1000f);
        Space.getInstance().setViewSpace(currentScene.getCurrentCamera());
        Space.getInstance().setModelSpace(currentScene.getTerrain());
        ShaderController.getInstance().getByName("Normal").setUniform("modelSpace", Space.getInstance().getModelSpace());

        render.drawVao(currentScene.getTerrain());
        
        for(GameObject object : currentScene.getObjects())
        {
            Space.getInstance().setModelSpace(object);
            
            ShaderController.getInstance().getByName("Normal").setUniform("viewSpace", Space.getInstance().getViewSpace());
            ShaderController.getInstance().getByName("Normal").setUniform("projectionSpace", Space.getInstance().getProjectionSpace());
            ShaderController.getInstance().getByName("Normal").setUniform("modelSpace", Space.getInstance().getModelSpace());
            
            render.drawVao(object);
        }
        
        ShaderController.getInstance().getByName("Normal").unbind();
    }
    
}
