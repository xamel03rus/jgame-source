/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.geometry;

import insane.jiraffe.basic.GameObject;
import java.util.List;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class RayCast {
    
    public GameObject object = null;

    public GameObject collide(Vector3f from,Vector3f to,List<GameObject> objects)
    {
        object = null;
        
        Ray ray = new Ray(from,to);
        
        Vector3f min = new Vector3f();
        Vector3f max = new Vector3f();
        
        float distance = Float.POSITIVE_INFINITY;
        
        for(GameObject obj : objects)
        {
            float distanceToObject;
            
            Vector3f[] v = obj.getMesh().vertices;
            int[] index = obj.getMesh().indexes;
            
            for(int i = 0; i < index.length; i+=3)
            {
                Vector3f a = new Vector3f(v[index[i]]).add(obj.transform.position);
                Vector3f b = new Vector3f(v[index[i+1]]).add(obj.transform.position);
                Vector3f c = new Vector3f(v[index[i+2]]).add(obj.transform.position);
                
                distanceToObject = ray.intersectionTriangle(a,b,c);
            
                if(distance > distanceToObject && distanceToObject != -1f)
                {
                    distance = distanceToObject;
                    object = obj;
                    
                    break;
                }
            }
        }
        
        return object;
    }
}
