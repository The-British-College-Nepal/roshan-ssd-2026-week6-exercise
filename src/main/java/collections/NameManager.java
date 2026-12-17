
package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Manages a collection of names.
 */
public class NameManager {

    private final List<String> names;

    /**
     * Creates an empty NameManager.
     */
    public NameManager() {
        names = new ArrayList<>();
    }

    /**
     * Adds a name if it is not null.
     *
     * @param name the name to add
     */
    public void addName(String name) {
        if (name != null) {
            names.add(name);
        }
    }

    /**
     * Returns a copy of the names list.
     *
     * @return a copy of the names
     */
    public List<String> getNames() {
        return new ArrayList<>(names);
    }

    /**
     * Prints all names.
     */
    public void printNames() {
        for (String name : names) {
            System.out.println(name);
        }
    }

    /**
     * Removes names longer than 15 characters
     * using an Iterator.
     */
    public void removeLongNames() {
        Iterator<String> iter = names.iterator();

        while (iter.hasNext()) {
            String name = iter.next();

            if (name.length() > 15) {
                iter.remove();
            }
        }
    }
}
