/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;

import insane.jiraffe.geometry.Terrain;
import insane.jiraffe.graphic.Camera;
import insane.jiraffe.graphic.Light;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class Scene extends Modular {
    private final List<GameObject> objects = new ArrayList<>();
    private final List<Camera> cameras = new ArrayList<>();
    
    private Camera currentCamera;
    
    Terrain terrain;
    
    public Light light = new Light();
    
    public List<GameObject> getObjects()
    {
        return objects;
    }
    
    public void addObject(GameObject s)
    {
        objects.add(s);
    }
    
    public List<Camera> getCameras()
    {
        return cameras;
    }
    
    public Camera getCurrentCamera()
    {
        return currentCamera;
    }
    
    public Terrain getTerrain()
    {
        return terrain;
    }
    
    public void setCurrentCamera(Camera cam)
    {
        currentCamera = cam;
    }
    
    public void setTerrain(Terrain t)
    {
        terrain = t; 
    }
    
    public void addCamera()
    {
        cameras.add(new Camera());
    }
    
    public void removeCamera(Camera cam)
    {
        cameras.remove(cam);
    }

    @Override
    public void update() {
        firstUpdate();
        
        objects.forEach((object) -> {
            object.update();
        });
        
        currentCamera.update();
    }

}
