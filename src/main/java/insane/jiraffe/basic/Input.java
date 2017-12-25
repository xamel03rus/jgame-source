/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;

import insane.jiraffe.graphic.Window;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public final class Input {
    
    public static float[] cursorPosition = new float[]{0,0};
    public static float[] prevCursorPosition = new float[]{0,0};
    
    public static boolean[] keys = new boolean[65536];
    public static boolean[] mouseButtons = new boolean[10];
    
    
    
    public static boolean isKeyDown(int keycode) {
        return keys[keycode];
    }
    
    public static boolean isMouseButtonDown(int button) {
        return mouseButtons[button];
    }
    
    public static float[] getCursorPosition()
    {
        return new float[]{
            2f * cursorPosition[0] / Window.sizes[0] - 1f,
            1f - 2f * cursorPosition[1] / Window.sizes[1]
        };
    }
    
    public static float[] getPrevCursorPosition()
    {
        return new float[]{
            2f * prevCursorPosition[0] / Window.sizes[0] - 1f,
            1f - 2f * prevCursorPosition[1] / Window.sizes[1]
        };
    }
    
}
