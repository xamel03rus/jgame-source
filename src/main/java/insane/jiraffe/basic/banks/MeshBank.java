/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
package insane.jiraffe.basic.banks;

import insane.jiraffe.basic.banks.Bank;
import insane.jiraffe.graphic.Material;
import insane.jiraffe.geometry.Mesh;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.joml.Vector2f;
import org.joml.Vector3f;

/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public class MeshBank extends Bank {

    public MeshBank() {
        super("/models/");
    }

    @Override
    public void load(String name) {
        ArrayList<Vector3f> vertices = new ArrayList<>();
        ArrayList<Vector2f> textures = new ArrayList<>();
        ArrayList<Vector3f> normals = new ArrayList<>();
        ArrayList<Face> faces = new ArrayList<>();
        
        InputStreamReader reader = new InputStreamReader(this.getClass().getResourceAsStream(pathPrefix + name));
        
        try(BufferedReader buf = new BufferedReader(reader))
        {
            String line;

            while((line = buf.readLine()) != null)
            {
                String[] tokens = line.split("\\s+");

                switch (tokens[0]) {
                    case "v":
                        vertices.add(new Vector3f(
                                Float.parseFloat(tokens[1]),
                                Float.parseFloat(tokens[2]),
                                Float.parseFloat(tokens[3]))
                        );
                        break;
                    case "vt":
                        textures.add(new Vector2f(
                                Float.parseFloat(tokens[1]),
                                Float.parseFloat(tokens[2]))
                        );
                        break;
                    case "vn":
                        normals.add(new Vector3f(
                                Float.parseFloat(tokens[1]),
                                Float.parseFloat(tokens[2]),
                                Float.parseFloat(tokens[3]))
                        );
                        break;
                    case "f":
                        faces.add(new Face(new String[]{tokens[1], tokens[2], tokens[3]}));
                        break;
                    default:
                        // Ignore other lines
                        break;
                }
            }

            Vector3f[] v = vertices.toArray(new Vector3f[vertices.size()]);
            Vector3f[] vn = new Vector3f[vertices.size()];
            int[] index = new int[faces.size() * 3];
            float[] t = new float[textures.size() * 2];
            
            Vector3f nCoord;
            for(int i = 0; i < faces.size(); i++)
            {
                for(int j = 0; j < 3;j++)
                {
                    index[i * 3 + j] = faces.get(i).v[j] - 1;
                    nCoord = normals.get(faces.get(i).vn[j] - 1);

                    if(nCoord != null)
                        vn[faces.get(i).v[j] - 1] = nCoord;
                }
            }
            
            Mesh m = new Mesh(v,vn,index,t);

            elements.put(name, m);

            Material defaultMaterial = new Material();
            m.setMaterial(defaultMaterial);
            
        } catch (IOException ex) {
            Logger.getLogger(MeshBank.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public class Face {

        public int[] v = new int[3];
        public int[] vt = new int[3];
        public int[] vn = new int[3];
        
        public Face(String faces[])
        {
            v = new int[]{0,0,0};
            vt = new int[]{0,0,0};
            vn = new int[]{0,0,0};
            
            for(int i = 0; i < faces.length; i++)
            {
                String[] tokens = faces[i].split("/");
                
                v[i] = Integer.parseInt(tokens[0]);
                
                if(tokens.length > 1)
                {
                    if(!"".equals(tokens[1]))
                        vt[i] = Integer.parseInt(tokens[1]);
                    if(tokens.length > 2 && !"".equals(tokens[2]))
                        vn[i] = Integer.parseInt(tokens[2]);
                }
            }
        }

    }
    
}
