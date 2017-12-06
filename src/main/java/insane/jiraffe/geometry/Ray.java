/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.geometry;

import org.joml.Intersectionf;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class Ray {
    
    Vector3f begin;
    Vector3f direction;
    
    public Ray(Vector3f b,Vector3f dir)
    {
        begin = b;
        direction = dir;
    }
    
    public float intersectionTriangle(Vector3f a,Vector3f b,Vector3f c)
    {
        return Intersectionf.intersectRayTriangle(begin, direction, a, b, c, 0.01f);
    }
}
