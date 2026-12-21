public class Main {
    public static void main(String[] args) {

        MySet<Integer> set1 = new MySet<>();

        System.out.println(set1.add(10));
        System.out.println(set1.add(20));
        System.out.println(set1.add(30));
        System.out.println(set1.add(10));

        System.out.println("Size: " + set1.size());
        System.out.println("Contains 20: " + set1.contains(20));
        System.out.println("Contains 50: " + set1.contains(50));

        System.out.println("Remove 20: " + set1.remove(20));
        System.out.println("Remove 50: " + set1.remove(50));

        MySet<Integer> set2 = new MySet<>();

        set2.add(30);
        set2.add(40);
        set2.add(50);

        System.out.println("Contains all: " + set1.containsAll(set2));
        System.out.println("Add all: " + set1.addAll(set2));
        System.out.println("Size: " + set1.size());

        System.out.println("Contains all: " + set1.containsAll(set2));

        System.out.println("Elements:");

        for (Integer e : set1) {
            System.out.println(e);
        }

        System.out.println("Retain all: " + set1.retainAll(set2));
        System.out.println("Size: " + set1.size());

        System.out.println("Remove all: " + set1.removeAll(set2));
        System.out.println("Empty: " + set1.isEmpty());

        set1.add(100);
        set1.clear();

        System.out.println("Empty after clear: " + set1.isEmpty());
    }
}