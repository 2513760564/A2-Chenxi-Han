import java.util.Comparator;

//Provides an alternative ordering of visitors by name and then by ticket type.
public class VisitorNameComparator implements Comparator<Visitor> {

    /**
     * Compares two visitors by name in ascending order.
     * If their names are equal, compares their ticket types.
     */
    @Override 
    public int compare(Visitor first, Visitor second) {

        int nameComparison = first.getName().compareTo(second.getName());
        if (nameComparison != 0) {
            return nameComparison;
        }

        return first.getTicketType().compareTo(second.getTicketType());
    }
}