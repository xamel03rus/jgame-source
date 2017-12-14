/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.physics.components;

import insane.jiraffe.basic.Component;
import insane.jiraffe.basic.GameObject;
import insane.jiraffe.basic.Modular;
import insane.jiraffe.geometry.Terrain;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class GravityComponent extends Component {
    
    Terrain terrain;
    
    float g = 0.98f;
    
    public GravityComponent(Modular module) {
        super(module);
    }
    
    public void setTerrain(Terrain ter)
    {
        terrain = ter;
    }
    
    @Override
    public void update()
    {
        GameObject object = (GameObject) doll;
        
        object.physics.a = new Vector3f(0,-g,0);
        object.physics.v.add(new Vector3f(object.physics.a).mul(0.001f));
        object.transform.position.add(object.physics.v);
        
        if(object.transform.position.y <= terrain.calcHeight(object.transform.position))
        {
            object.physics.a = new Vector3f();
            object.physics.v = new Vector3f();
            object.transform.position.y = 0;
        }
    }
    
}
