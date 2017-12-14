/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.helpers;

import org.joml.Vector2f;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class Console {
  
    public static void log(Vector2f v)
    {
        System.out.println(v.x + "/" + v.y);
    }
    
    public static void log(Vector3f v)
    {
        System.out.println(v.x + "/" + v.y + "/" + v.z);
    }
    
    public static void log(Float f)
    {
        System.out.println(f);
    }
    
    public static void log(String str)
    {
        System.out.println(str);
    }
    
}
