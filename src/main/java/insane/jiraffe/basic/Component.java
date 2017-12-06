/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic;

import insane.jiraffe.basic.interfaces.Variable;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public abstract class Component implements Variable {
    
    protected Modular doll;
    
    public Component(Modular module)
    {
        doll = module;
    }
    
    @Override
    public void firstUpdate() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void update() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void lastUpdate() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void up() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void down() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}
