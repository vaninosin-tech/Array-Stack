public class TestStack {
    public static void main(String[] args) {
        System.out.println("=== Тест стека ===\n");

        ArrayStack stack = new ArrayStack(3);

        System.out.println("\n--- Добавляем элементы ---");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40); // попытка добавить в полный стек

        System.out.println("\n--- Смотрим верхний элемент ---");
        stack.peek();

        System.out.println("\n--- Удаляем элементы ---");
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop(); // попытка удалить из пустого стека

        System.out.println("\n--- Проверка на пустоту ---");
        System.out.println("Стек пуст? " + stack.isEmpty());
    }
}