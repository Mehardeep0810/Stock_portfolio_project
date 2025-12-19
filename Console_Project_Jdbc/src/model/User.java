package model;

public class User {
    private String username;
    private String password;
    private String name;
    private String address;
    private String phone;
    private String email;

    public User(String username, String password, String name, String address, String phone, String email) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
}
