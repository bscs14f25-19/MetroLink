package Metrolnk;


public class Location {

    private String name;
    private char type;

    public Location(String name, char type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public char getType() {
        return type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(char type) {
        this.type = type;
    }

    public void display() {
        System.out.println("Location: " + name);

        if (type == 'H') {
            System.out.println("Type: Hospital");
        } else {
            System.out.println("Type: Normal");
        }
    }
}
