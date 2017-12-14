/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;

import insane.jiraffe.basic.interfaces.Variable;
import insane.jiraffe.graphic.GraphicLibrary;
import insane.jiraffe.graphic.ShaderController;
import insane.jiraffe.gui.GUI;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class GameEngine implements Variable {

    /**
     * Current graphic library
     */
    GraphicLibrary graphic;
    
    /**
     * SceneManager class for manage scenes
     */
    public SceneManager sceneManager;
    
    /**
     * Constructor with GraphicLibrary depencies
     * @param g 
     */
    public GameEngine(GraphicLibrary g)
    {
        graphic = g;
        
        sceneManager = new SceneManager(graphic.render,graphic.window);
    }

    @Override
    public void update() {
        
        sceneManager.init();
        GUI.getInstance().init();
        
        while ( !graphic.window.isClosed() ) {
            
            graphic.firstUpdate();

            sceneManager.update();
            sceneManager.render();
            //sceneManager.renderNormals();
            //sceneManager.renderCollisionBox();
            
            GUI.getInstance().render();
            GUI.getInstance().update();
            
            graphic.update();
            graphic.lastUpdate();
            
        }
    }

    @Override
    public void up() {
        graphic.up();
        
        try
        {
            ShaderController.getInstance().createMain(graphic.createShader());
            //ShaderController.getInstance().createNormal(graphic.createShader());
            ShaderController.getInstance().createGUI(graphic.createShader());
            //ShaderController.getInstance().createCollision(graphic.createShader());
            
            Resource.getInstance().setGraphic(graphic);
            
        } catch(Exception ex) {
            System.out.println("Cant initialize shaders");
        }
        
        GUI.getInstance().setRender(graphic.render);
    }

    @Override
    public void down() {
        graphic.down();
    }

    @Override
    public void firstUpdate() {
        
    }

    @Override
    public void lastUpdate() {
        
    }
    
}
