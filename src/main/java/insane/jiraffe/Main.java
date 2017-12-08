package insane.jiraffe;

import insane.jiraffe.basic.GameEngine;
import insane.jiraffe.basic.MeshBank;
import insane.jiraffe.basic.PrimitivesFactory;
import insane.jiraffe.basic.GameObject;
import insane.jiraffe.basic.Input;
import insane.jiraffe.basic.Scene;
import insane.jiraffe.geometry.Mesh;
import insane.jiraffe.geometry.Space;
import insane.jiraffe.geometry.Terrain;
import insane.jiraffe.geometry.TerrainGenerator;
import insane.jiraffe.graphic.opengl.OpenGL;
import insane.jiraffe.physics.components.GravityComponent;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_S;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_W;

/**
 *
 * @author Григорий
 */
public class Main {
    
    public void run()
    {
        GameEngine engine;
        
        OpenGL gl = new OpenGL();

        engine = new GameEngine(gl);
        engine.up();
        
        engine.sceneManager.addScene();
        Scene s = (Scene) engine.sceneManager.getScenesList().get(0);
                
        GameObject obj;
        MeshBank bank = new MeshBank();
        
        bank.load("cube.obj");
        Mesh m = (Mesh) bank.getByName("cube.obj");
        obj = new GameObject();
        obj.setMesh(m);
        obj.transform.position = new Vector3f(0f,0f,-6f);
        s.addObject(obj);
        
//        GravityComponent gravity = new GravityComponent(obj);
//        obj.addComponent(gravity);
        
        bank.load("dragon.obj");
        Mesh m2 = (Mesh) bank.getByName("dragon.obj");
        obj = new GameObject();
        obj.setMesh(m2);
        obj.transform.position = new Vector3f(0,0,-5f);
        
        ObjectControllerComponent componen = new ObjectControllerComponent(obj);
        obj.addComponent(componen);
        s.addObject(obj);
        
        s.light.transform.position = new Vector3f(0,60f,10f);
        
//        Terrain terrain = PrimitivesFactory.generateTerrain(100, 100);
//        terrain.transform.position = new Vector3f(-50f,-5f,-50f);
//        s.setTerrain(terrain);
        
        float[] map = TerrainGenerator.DiamondSquare(64);
        Terrain terrain = PrimitivesFactory.generateTerrainFromHeightMap(map,64);
        terrain.transform.position = new Vector3f(0f,-5f,0f);
        s.setTerrain(terrain);
        
        engine.sceneManager.setCurrentScene(s);
        
        s.addComponent(new MousePickerComponent(s));
        
//        ObjectCameraControllerComponent component = new ObjectCameraControllerComponent(s.getCurrentCamera());
//        component.object = obj;
//        
//        s.getCurrentCamera().addComponent(component);

        CameraControllerComponent component = new CameraControllerComponent(s.getCurrentCamera());
       
        s.getCurrentCamera().addComponent(component);

//        GUIPanel panel = new GUIPanel();
//        panel.transform.position = new Vector2f(0.75f,0f);
//        panel.transform.scale = new Vector2f(0.25f,1f);
//        panel.setTexture((Texture) Resource.getInstance().getTextureBank().getByName("gui_panel.png"));
//
//        GUI.getInstance().attach(panel);
        
        engine.update();
        engine.down();

        System.exit(0);
    }
    
    public static void main(String[] args) {
        new Main().run();
    }
    
}
