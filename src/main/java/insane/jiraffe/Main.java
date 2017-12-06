package insane.jiraffe;

import insane.jiraffe.basic.GameEngine;
import insane.jiraffe.basic.MeshBank;
import insane.jiraffe.basic.PrimitivesFactory;
import insane.jiraffe.basic.GameObject;
import insane.jiraffe.basic.Scene;
import insane.jiraffe.geometry.Mesh;
import insane.jiraffe.geometry.Terrain;
import insane.jiraffe.geometry.TerrainGenerator;
import insane.jiraffe.graphic.TextureLoader;
import insane.jiraffe.graphic.opengl.OpenGL;
import insane.jiraffe.graphic.opengl.TextureGL;
import insane.jiraffe.gui.GUI;
import insane.jiraffe.gui.GUIPanel;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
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

        engine = new GameEngine(gl);
        engine.up();
        
        engine.sceneManager.addScene();
        Scene s = (Scene) engine.sceneManager.getScenesList().get(0);
                
        GameObject obj;
        MeshBank bank = new MeshBank();
        
        bank.load("/models/cube.obj");
        Mesh m = (Mesh) bank.getByName("/models/cube.obj");
        obj = new GameObject();
        obj.setMesh(m);
        obj.transform.position = new Vector3f(0f,0f,-6f);
        s.addObject(obj);
        
        bank.load("/models/dragon.obj");
        Mesh m2 = (Mesh) bank.getByName("/models/dragon.obj");
        obj = new GameObject();
        obj.setMesh(m2);
        obj.transform.position = new Vector3f(0,0,-5f);
        s.addObject(obj);
        
        s.light.transform.position = new Vector3f(0,60f,10f);
        
        Terrain terrain = PrimitivesFactory.generateTerrain(100, 100);
        terrain.transform.position = new Vector3f(-50f,-5f,-50f);
        s.setTerrain(terrain);
        
//        float[] map = TerrainGenerator.DiamondSquare(64);
//        Terrain terrain = PrimitivesFactory.generateTerrainFromHeightMap(map,64);
//        terrain.transform.position = new Vector3f(0f,-5f,0f);
//        s.setTerrain(terrain);
        
        engine.sceneManager.setCurrentScene(s);
        
        s.addComponent(new MousePickerComponent(s));
        s.getCurrentCamera().addComponent(new CameraControllerComponent(s.getCurrentCamera()));

        TextureLoader textureloader = null;
        try {
                
            
            TextureGL texture = (TextureGL) gl.createTexture();
            texture.load(textureloader.getBuffer(), textureloader.getWidth(), textureloader.getHeight());
            
            GUIPanel panel = new GUIPanel();
            panel.transform.position = new Vector2f(0.5f,0.5f);
            panel.transform.scale = new Vector2f(0.25f,0.25f);
            panel.setTexture(texture);
            
            GUIPanel panel2 = new GUIPanel();
            panel2.transform.position = new Vector2f(0.3f,0.6f);
            panel2.transform.scale = new Vector2f(0.25f,0.25f);
            panel2.setTexture(texture);
            
            GUI.getInstance().attach(panel);
            GUI.getInstance().attach(panel2);
        } catch (IOException ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        engine.update();
        engine.down();

        System.exit(0);
    }
    
    public static void main(String[] args) {
        new Main().run();
    }
    
}
