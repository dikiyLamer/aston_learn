package aston.first;

import java.util.*;

public class Address implements Cloneable {
    private String city;
    private String street;
    private int[] zipCodes;
    private String[] tags;
    private List<Phone> phones;

    public Address(String city, String street, int[] zipCodes,
                   String[] tags, List<Phone> phones) {
        this.city = city;
        this.street = street;
        this.zipCodes = zipCodes;
        this.tags = tags;
        this.phones = phones;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city == null ? "" : city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street == null ? "" : street;
    }

    public int[] getZipCodes() {
        return zipCodes;
    }

    public void setZipCodes(int[] zipCodes) {
        this.zipCodes = zipCodes == null ? new int[0] : zipCodes;
    }

    public String[] getTags() {
        return tags;
    }

    public void setTags(String[] tags) {
        this.tags = tags;
    }

    public List<Phone> getPhones() {
        return phones;
    }

    public void setPhones(List<Phone> phones) {
        this.phones = phones;
    }

    @Override
    public Address clone() {
        try {
            Address copy = (Address) super.clone();

            copy.zipCodes = this.zipCodes.clone();
            copy.tags = this.tags.clone();
            copy.phones = new ArrayList<>(this.phones.size());

            for (Phone phone : this.phones) {
                copy.phones.add(phone.clone());
            }

            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return "Address{city='" + city + "', street='" + street +
                "', zipCodes=" + Arrays.toString(zipCodes) +
                ", tags=" + Arrays.toString(tags) +
                ", phones=" + phones + "}";
    }

}