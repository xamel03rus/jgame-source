package insane.jiraffe;

import insane.jiraffe.basic.GameEngine;
import insane.jiraffe.basic.banks.MeshBank;
import insane.jiraffe.basic.PrimitivesFactory;
import insane.jiraffe.basic.GameObject;
import insane.jiraffe.basic.Resource;
import insane.jiraffe.basic.Scene;
import insane.jiraffe.basic.controllers.GraphicController;
import insane.jiraffe.geometry.Mesh;
import insane.jiraffe.geometry.Terrain;
import insane.jiraffe.geometry.world.TerrainGenerator;
import insane.jiraffe.graphic.texture.Texture;
import insane.jiraffe.graphic.opengl.OpenGL;
import insane.jiraffe.gui.GUI;
import insane.jiraffe.gui.GUIButton;
import insane.jiraffe.gui.GUIPanel;
import insane.jiraffe.gui.font.GUIFont;
import insane.jiraffe.gui.templates.configs.mainConfigPanel;
import insane.jiraffe.helpers.Console;
import insane.jiraffe.physics.components.GravityComponent;
import java.awt.Font;
import java.io.IOException;
import org.joml.Vector2f;
import org.joml.Vector3f;

/**
 *
 * @author Григорий
 */
public class Main {
    
    public void run()
    {
        GameEngine engine;
        
        OpenGL gl = new OpenGL();

        GraphicController.getInstance().setGL(gl);

        engine = new GameEngine(gl);
        engine.up();
        
        gl.setVertexMode(0);
        
        engine.sceneManager.addScene();
        Scene s = (Scene) engine.sceneManager.getScenesList().get(0);
                
        GameObject obj;
        MeshBank bank = new MeshBank();
        
        bank.load("cube.obj");
        Mesh m = (Mesh) bank.getByName("cube.obj");
        obj = new GameObject();
        obj.setMesh(m);
        obj.transform.position = new Vector3f(0f,6f,-6f);
        s.addObject(obj);
 
        Terrain terrain = PrimitivesFactory.createPlane(1);
        terrain.transform.position = new Vector3f(-50f,-1f,-50f);
        s.setTerrain(terrain);
    
        TerrainGenerator generator = new TerrainGenerator();
        
//        generator.createMap(64,0.8f);
//        generator.saveHeigtmap();
//        Terrain terrain = PrimitivesFactory.generateTerrainFromHeightMap(generator.getHeightMap(),64);
//        terrain.transform.position = new Vector3f(0f,-5f,0f);
//        s.setTerrain(terrain);

//        Terrain terrain = PrimitivesFactory.generateTerrainFromHeightMap("/maps/heightmap.png");
//        terrain.transform.position = new Vector3f(0f,60f,0f);
//        s.setTerrain(terrain);
           
//        bank.load("dragon.obj");
//        Mesh m2 = (Mesh) bank.getByName("dragon.obj");
//        obj = new GameObject();
//        obj.setMesh(m2);
//        obj.transform.position = new Vector3f(0,0,-5f);
        
        ObjectControllerComponent componen = new ObjectControllerComponent(obj);
        obj.addComponent(componen);
        s.addObject(obj);
        
        GravityComponent gravity = new GravityComponent(obj);
        gravity.setTerrain(terrain);
        obj.addComponent(gravity);
        
        
        s.light.transform.position = new Vector3f(0,60f,10f);
        
        engine.sceneManager.setCurrentScene(s);
        
        s.addComponent(new MousePickerComponent(s));
        
//        ObjectCameraControllerComponent component = new ObjectCameraControllerComponent(s.getCurrentCamera());
//        component.object = obj;
//        
//        s.getCurrentCamera().addComponent(component);

//        CameraControllerComponent component = new CameraControllerComponent(s.getCurrentCamera());
//       

          FreeCameraControllerComponent component = new FreeCameraControllerComponent(s.getCurrentCamera());
          s.getCurrentCamera().transform.position.y = 1f;
          s.getCurrentCamera().addComponent(component);

//        GUIPanel panel = new GUIPanel();
//        panel.transform.position = new Vector2f(0.75f,0f);
//        panel.transform.scale = new Vector2f(0.25f,1f);
//        panel.setTexture((Texture) Resource.getInstance().getTextureBank().getByName("gui_panel.png"));
//
//        GUIButton button = new GUIButton();
//        button.transform.position = new Vector2f(0.25f,0.25f);
//        button.transform.scale = new Vector2f(0.1f,0.1f);
//        button.setTexture((Texture) Resource.getInstance().getTextureBank().getByName("gui_button.png"));
//        button.onClickEvent = () -> {
//            System.out.println("you click me");
//        };
//        button.onHoverEvent = () -> {
//            
//            System.out.println("you hover me");
//            button.setTexture((Texture) Resource.getInstance().getTextureBank().getByName("gui_button_hover.png"));
//            
//        };
//        
//        panel.attach(button);
//        
//        GUI.getInstance().attach(panel);

        mainConfigPanel panel = new mainConfigPanel();
        panel.transform.position = new Vector2f(0.75f,0f);
        panel.transform.scale = new Vector2f(0.25f,1f);
        panel.setTexture((Texture) Resource.getInstance().getTextureBank().getByName("gui_panel.png"));
        panel.build();
        
        GUI.getInstance().attach(panel);
        
        engine.update();
        engine.down();

        System.exit(0);
    }
    
    public static void main(String[] args) {
        new Main().run();
    }
    
}
