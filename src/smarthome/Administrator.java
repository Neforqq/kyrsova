package smarthome;

public class Administrator extends User {

    public Administrator(String id, String name, String password) {

        super(id, name, password);

    }

    @Override

    public String getRole() { return "Администратор"; }

}