package models;

public class Supplier {
    private int supplierId;
    private String name;
    private String contactNo;
    private String email;

    public Supplier() {}

    public Supplier(int supplierId, String name, String contactNo, String email) {
        this.supplierId = supplierId;
        this.name = name;
        this.contactNo = contactNo;
        this.email = email;
    }

    public int getSupplierId() { return supplierId; }
    public String getName() { return name; }
    public String getContactNo() { return contactNo; }
    public String getEmail() { return email; }

    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }
    public void setName(String name) { this.name = name; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
    public void setEmail(String email) { this.email = email; }
}
