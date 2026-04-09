import java.io.Serializable;

public class Students implements Serializable {
    private int  id;
    private String Name;
    private String address;

    public Students(){}

    public Students(int id, String Name, String address) {
        this.id = id;
        this.Name = Name;
        this.address = address;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }
    public void setName(String name) {
        Name = name;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return String.format("ID: %-5d| Name: %-25s| Address: %-20s", id, Name, address);
    }
}
