/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.geometry;

import insane.jiraffe.basic.GameObject;
import insane.jiraffe.graphic.Camera;
import insane.jiraffe.gui.GUIObject;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public enum Space {
    
    INSTANCE;

    public static Space getInstance()
    {
        return INSTANCE;
    }
    
    private Matrix4f projectionSpace = new Matrix4f();
    private Matrix4f modelSpace = new Matrix4f();
    private Matrix4f viewSpace = new Matrix4f();
    private Matrix4f GUISpace = new Matrix4f();
    
    //getters
    public final Matrix4f getProjectionSpace() {
        return projectionSpace;
    }
    
    public Matrix4f getModelSpace() {
        return modelSpace;
    }

    public Matrix4f getViewSpace()
    {
        return viewSpace;
    }
    
    public Matrix4f getGUISpace()
    {
        return GUISpace;
    }
    
    // setters
    public void setViewSpace(Camera camera) {
        viewSpace.identity();
        viewSpace.rotate((float)Math.toRadians(camera.transform.rotation.x), new Vector3f(1, 0, 0))
            .rotate((float)Math.toRadians(camera.transform.rotation.y), new Vector3f(0, 1, 0));
        viewSpace.translate(-camera.transform.position.x, -camera.transform.position.y, -camera.transform.position.z);
    }
    
    public void setProjectionSpace(float fov, float aspect, float near, float far) {
        projectionSpace = new Matrix4f().perspective(fov, aspect, near, far);
    }
    
    public void setModelSpace(GameObject object) {
        modelSpace.identity().translate(object.transform.position).
            rotateX((float)Math.toRadians(-object.transform.rotation.x)).
            rotateY((float)Math.toRadians(-object.transform.rotation.y)).
            rotateZ((float)Math.toRadians(-object.transform.rotation.z)).
            scale(object.transform.scale);
    }
    
    public void setGUISpace(GUIObject object) {
        GUISpace.identity().translate(new Vector3f(object.transform.position,0f),GUISpace).
           scale(new Vector3f(object.transform.scale,1f),GUISpace);
    }

}