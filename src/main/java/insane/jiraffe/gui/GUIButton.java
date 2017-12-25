/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package insane.jiraffe.gui;

import insane.jiraffe.gui.font.GUIText;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class GUIButton extends GUIObject {

    public GUIButton(String name) throws Exception
    {
        GUIText text = new GUIText(name);
        this.attach(text);
    }
    
}
