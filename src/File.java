

import java.io.Serializable;
public class File implements Serializable {
    private String name; // The name of the file
    private String type; // The type of file
    private int id; // An internal identifier for the file.
    public File(String name, String extension, int id) {
        this.name = name;
        this.type = extension;
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    @Override
    public String toString() {
        return "--<< " + name + " >>--\n" + type + "\n" + "ID:" + id;
    }
}
