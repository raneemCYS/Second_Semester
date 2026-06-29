package finalextraexercise;

public class Owner {

    private String name;
    private int id;

    public Owner(String name, int id) {
        setName(name);
        setId(id);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Illegal name");
        } else {
            this.name = name;
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Illegal id");
        } else {
            this.id = id;
        }
    }

    @Override
    public String toString() {
        return "name=" + name + ", id=" + id;
    }

}
