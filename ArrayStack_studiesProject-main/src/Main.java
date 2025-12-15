void main() {
    ArrayStack<Integer> stack = new ArrayStack<Integer>();
    stack.push(2);
    stack.push(4);
    stack.push(43432);
    stack.push(32432);
    stack.push(1);

    stack.push(1);
    stack.push(1);
    stack.push(1);
    stack.push(1000);

    System.out.println("Capacity: " + stack.getInitialCapacity());
    System.out.println("Size: " + stack.size());
    System.out.println("Capacity: " + stack.getInitialCapacity());
    System.out.println("Pop: " + stack.pop());
    System.out.println("Size: " + stack.size());

    System.out.println("----------------------");
    System.out.println(stack);


}
