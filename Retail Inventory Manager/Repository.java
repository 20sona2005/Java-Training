
import java.util.ArrayList;

class Repository<T extends RepositoryItem> {

    ArrayList<T> items = new ArrayList<>();

    void add(T item) {
        items.add(item);
    }

    void remove(String id) {
        items.removeIf(item -> item.getId().equals(id));
    }

    T findById(String id) {

        for (T item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }

        return null;
    }

    void displayAll() {

        for (T item : items) {
            item.display();
        }
    }
}
