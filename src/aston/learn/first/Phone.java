package aston.first;

public class Phone implements Cloneable {
    private String number;
    private boolean isActive;

    public Phone(String number, boolean isActive) {
        setNumber(number);
        setActive(isActive);
    }

    public String getNumber() { return number; }

    public void setNumber(String number) {
        this.number = number == null ? "" : number;
    }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    @Override
    public Phone clone() {
        try {
            return (Phone) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return "Phone{number='" + number + "', isActive=" + isActive + "}";
    }
}