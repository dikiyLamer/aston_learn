package aston.first;

public class MutablePerson implements Cloneable {
    private String name;
    private Address address;

    public MutablePerson(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public MutablePerson clone() {
        try {
            MutablePerson copy = (MutablePerson) super.clone();
            copy.address = this.address.clone();
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return "MutablePerson{name='" + name + "', address=" + address + "}";
    }
}