/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.physics.components;

import insane.jiraffe.basic.Component;
import insane.jiraffe.basic.GameObject;
import insane.jiraffe.basic.Modular;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class GravityComponent extends Component {
    
    float g = 0.98f;
    
    public GravityComponent(Modular module) {
        super(module);
    }
    
    @Override
    public void update()
    {
        GameObject object = (GameObject) doll;
        
        object.physics.a = new Vector3f(0,-g,0);
        object.physics.v = new Vector3f(object.physics.a).mul(0.125f);
        
        object.transform.position.add(object.physics.v); 
    }
    
}
