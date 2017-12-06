/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic.interfaces;

import java.util.UUID;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public abstract class Simple {
    
        private final UUID id;
        private String name;

        public Simple()
        {
           id = UUID.randomUUID();
           name = id.toString();
        }
        
        // getters
        public UUID getId()
        {
            return id;
        }
        public String getName()
        {
            return name;
        }
        
        //setters
        public void setName(String n)
        {
            name = n;
        }
    
        public boolean isNull()
        {
            return this == null;
        }
}
