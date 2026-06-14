public class Main {
    public static void main(String[] args) {
        MyList list = new MyList();

        list.add(10);
        list.add(20);
        list.add(30);

        list.add(1, 15); 

        System.out.println("Element at 1: " + list.get(1));

        list.remove(2);

        System.out.println("Size: " + list.size());
        System.out.println("Capacity: " + list.capacity());
    }
}