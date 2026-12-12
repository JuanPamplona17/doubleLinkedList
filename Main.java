public class Main {
    public static void main(String[] args) {
        DoublyLinkedList<String> list1 = new DoublyLinkedList<>();
        list1.insert("manzana");
        list1.insert("banano");
        list1.insert("naranja");
        list1.insert("sandia");
        list1.insert("mandarina");

        DoublyLinkedList<String> list2 = new DoublyLinkedList<>();
        list2.insert("uva");
        list2.insert("pera");
        list2.insert("durasno");
        list2.insert("melon");
        list2.insert("aguacate");

        // lista 1
        System.out.println("\nlista 1:");
        list1.printList();

        System.out.println("\ntamaño de la lista: " + list1.getSize());
        System.out.println("\nelemento en el indice 2: " + list1.get(2));
        System.out.println("\ncontiene 'banano': " + list1.contains("banano"));
        System.out.print("\nelementos de la lista: ");
        list1.printList();

        list1.remove("banano");
        System.out.print("\nlista despues de eliminar 'banano': ");
        list1.printList();

        list1.replace("manzana", "ceresa");
        System.out.print("\nlista despues de remplazar 'manzana' con 'ceresa': ");
        list1.printList();

        // lista 2
        System.out.println("\nlista 2:");
        list2.printList();

        list1.concatenate(list2);
        System.out.println("\nlista 1 luego de concatenar:");
        list1.printList();
    }
}
