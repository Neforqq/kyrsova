package smarthome;

import java.io.Serializable;

public abstract class User implements Serializable {

    protected String id;

    protected String name;

    protected String password;

    public User(String id, String name, String password) {

        this.id = id;

        this.name = name;

        this.password = password;

    }

    public String getId() { return id; }

    public String getName() { return name; }

    public boolean checkPassword(String pwd) { return this.password.equals(pwd); }

    public abstract String getRole();

}
