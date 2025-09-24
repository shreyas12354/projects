
import java.util.HashMap;

class ContactBook<K, V> {

    private HashMap<K, V> cB = new HashMap<>();

    public void search(K name) {
        if (cB.containsKey(name)) {
            System.out.println("User Present!\n" + name + "\'s contact:" + cB.get(name));
        } else {
            System.out.println("Name not present in contact book");
        }
    }

    public void add(K name, V phno) {
        cB.put(name, phno);
    }

    public void update(K name, V newPhno) {
        cB.put(name, newPhno);
    }

    public void delete(K name) {
        if (!cB.isEmpty()) {
            cB.remove(name);
            System.err.println("Deleted name: " + name);
        } else {
            System.out.println("Contact Book empty!");
        }
    }

}

class contactBookHashMap {

    public static void main(String[] args) {
        ContactBook<String, String> cB = new ContactBook<>();
        cB.add("David", "555123455");
        cB.add("Sarah", "555-987-6543");
        cB.add("James", "555-555-0192");
        cB.search("David");
        cB.delete("David");
        cB.search("David");
        cB.update("Sarah", "69");
        cB.search("Sarah");
    }
}
