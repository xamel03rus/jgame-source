package insane.jiraffe.basic;

/*
 * Made by Insane
 * JiraffeEngine FreeSoftware
 */
import java.io.*;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author Insane <insane-russia-03@gmail.com>
 */
public enum Storage {
    INSTANCE;
        
    public static Storage getInstance()
    {
        return INSTANCE;
    }
    
    public String loadResource(String fileName) throws Exception {
        String result = "";

        try (InputStream in = result.getClass().getResourceAsStream(fileName);
                Scanner scanner = new Scanner(in, "UTF-8")) {
            result = scanner.useDelimiter("\\A").next();
        } 
        
        return result;
    }
    
    public byte[] get(String file)
    {
        try(FileInputStream stream=new FileInputStream(file)){
            
            byte[] buffer = new byte[stream.available()];
            stream.read(buffer);
            stream.close();
            
            return buffer;
        }
        catch(IOException ex){
            System.out.println(ex.getMessage());
        } 
        
        return null;
    }
    
    public InputStream getStream(String file)
    {
        return file.getClass().getResourceAsStream(file);
    }
    
    public boolean exists(String file)
    {
        File f = new File(file);
        
        return f.exists();
    }
    
    public boolean copy(String from, String to)
    {
        Path source  = Paths.get(from);
        Path target = Paths.get(to);

        try {
            Files.copy(source, target);
        } catch(FileAlreadyExistsException fae) {
            System.out.println(fae.toString());
            return false;
        } catch (IOException e) {
            System.out.println(e.toString());
            return false;
        }
        
        return true;
    }
    
    public boolean move(String from,String to)
    {
        Path source = Paths.get(from);
        Path target = Paths.get(to);

        try {
            Files.move(source, target);
        } catch(FileAlreadyExistsException fae) {
            System.out.println(fae.toString());
            return false;
        } catch (IOException e) {
            System.out.println(e.toString());
            return false;
        }
        
        return true;
    }
    
    public void create(String file) throws IOException
    {        
        if(!Storage.getInstance().exists(file))
        {
            Path path = Paths.get(file);
            
            if(path.getParent() != null)
            {
                File f = path.getParent().toFile();

                f.mkdir();
                f = path.toFile();
                
                if(f.isDirectory())
                    f.mkdir();
                else
                    f.createNewFile();
            }
            else
            {
                File f = path.toFile();
                f.createNewFile();
            }
        }
    }
    
    public boolean put(String file,byte[] buffer) throws IOException
    {
        if(!Storage.getInstance().exists(file))
            Storage.getInstance().create(file);
        
        try(FileOutputStream fos=new FileOutputStream(file))
        {
            fos.write(buffer, 0, buffer.length);
        }
        catch(IOException ex){
            System.out.println(ex.getMessage());
            return false;
        } 
        
        return true;
    }
    
    public FileOutputStream getOutputStream(String file) throws IOException
    {
        if(!Storage.getInstance().exists(file))
            Storage.getInstance().create(file);
        
        FileOutputStream stream = new FileOutputStream(file);
        
        return stream;
    }
    
    public boolean append(String file,byte[] buffer) throws IOException
    {
        int contentLength = 0;
        if(Storage.getInstance().exists(file))
        {
            byte[] content = Storage.getInstance().get(file);
 
            contentLength = content.length;
        }
        else
            Storage.getInstance().create(file);

        try(FileOutputStream fos=new FileOutputStream(file,true))
        {
            fos.write(buffer, 0, buffer.length);
            fos.close();
        }
        catch(IOException ex){
            System.out.println(ex.getMessage());
            return false;
        } 
        
        return true;
    }
    
    public void prepend(String file,byte[] buffer) throws IOException
    {
        byte[] all;
        byte[] content = null;
        
        if(Storage.getInstance().exists(file))
        {
            content = Storage.getInstance().get(file);
        }
        else
            Storage.getInstance().create(file);
        
        all = new byte [content.length + buffer.length];
        
        System.arraycopy(buffer, 0, all, 0,buffer.length);
        System.arraycopy(content, 0, all, buffer.length, content.length);
        
        try(FileOutputStream fos=new FileOutputStream(file))
        {
            fos.write(all, 0, all.length);
            fos.close();
        }
        catch(IOException ex){
            System.out.println(ex.getMessage());
        } 
    }
    
    public void delete(String dir)
    {
        File folder = new File(dir);
        
        if (folder.isDirectory()) {
            String[] children = folder.list();
            for (String file : children) {
                delete(folder + "/" + file);
            }
        }
        
        folder.delete();
    }
}
