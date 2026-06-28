package smarthome;

public class Resident extends User {

    public Resident(String id, String name, String password) {

        super(id, name, password);

    }

    @Override

    public String getRole() { return "Житель"; }

}