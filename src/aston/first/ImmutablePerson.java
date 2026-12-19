package aston.first;

public final class ImmutablePerson {
    private final MutablePerson person;

    public ImmutablePerson(MutablePerson person) {
        if (person == null) {
            throw new IllegalArgumentException("person must not be null");
        }
        this.person = person.clone();
    }

    public MutablePerson getPerson() {
        return person.clone();
    }

    public String getName() {
        return person.getName();
    }

    public Address getAddress() {
        return person.getAddress().clone();
    }

    @Override
    public String toString() {
        return "ImmutablePerson{name='" + getName() + "', address=" + getAddress() + "}";
    }
}