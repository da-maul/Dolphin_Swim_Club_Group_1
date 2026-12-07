package model;

public record Event(String name) {
    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Event otherEvent){
            return name.equalsIgnoreCase(otherEvent.name());
        }
        else return false;
    }
}
//wario &