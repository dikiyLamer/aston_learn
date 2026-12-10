package aston.first;

public class Phone implements Cloneable {
    private String number;
    private boolean isActive;

    public Phone(String number, boolean isActive) {
        this.number = number;
        this.isActive = isActive;
    }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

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
}