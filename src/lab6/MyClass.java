package lab6;

public class MyClass {

    // Публичные методы
    @Repeat(times = 2)
    public void publicMethod1() {
        System.out.println("Вызван публичный метод 1");
    }

    @Repeat(times = 3)
    public void publicMethod2() {
        System.out.println("Вызван публичный метод 2");
    }

    // Защищённые методы
    @Repeat(times = 2)
    protected void protectedMethod1() {
        System.out.println("Вызван защищённый метод 1");
    }

    @Repeat(times = 3)
    protected void protectedMethod2() {
        System.out.println("Вызван защищённый метод 2");
    }

    // Приватные методы с параметрами
    @Repeat(times = 2)
    private void privateMethod1(String text) {
        System.out.println("Приватный метод 1: " + text);
    }

    @Repeat(times = 3)
    private void privateMethod2(int number) {
        System.out.println("Приватный метод 2: " + number);
    }
}