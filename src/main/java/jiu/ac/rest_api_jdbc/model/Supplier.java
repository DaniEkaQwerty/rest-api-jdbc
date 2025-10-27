package jiu.ac.rest_api_jdbc.model;

public class Supplier {

    private int supplierId;
    private String supplierName;
    private String address;
    private String contact;

    public Supplier() {}

    public Supplier(int supplierId, String supplierName, String address, String contact) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.address = address;
        this.contact = contact;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return "Supplier{" +
                "supplierId=" + supplierId +
                ", supplierName='" + supplierName + '\'' +
                ", address='" + address + '\'' +
                ", contact='" + contact + '\'' +
                '}';
    }
}
