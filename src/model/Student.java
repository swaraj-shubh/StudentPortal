package model;

public class Student {
    private int id;
    private String name;
    private String email;
    private String password;
    private String branch;
    private int semester;

    // Constructor for registration (no id yet)
    public Student(String name, String email, String password, String branch, int semester) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.branch = branch;
        this.semester = semester;
    }

    // Full constructor (with id from DB)
    public Student(int id, String name, String email, String password, String branch, int semester) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.branch = branch;
        this.semester = semester;
    }

    // Getters
    public int getId()         { return id; }
    public String getName()    { return name; }
    public String getEmail()   { return email; }
    public String getPassword(){ return password; }
    public String getBranch()  { return branch; }
    public int getSemester()   { return semester; }

    // Setters
    public void setId(int id)             { this.id = id; }
    public void setName(String name)      { this.name = name; }
    public void setEmail(String email)    { this.email = email; }
    public void setPassword(String pass)  { this.password = pass; }
    public void setBranch(String branch)  { this.branch = branch; }
    public void setSemester(int sem)      { this.semester = sem; }

    @Override
    public String toString() {
        return "Student[id=" + id + ", name=" + name + ", email=" + email + "]";
    }
}
