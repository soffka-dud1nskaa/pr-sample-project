package lab6;

import java.lang.reflect.Method;

public class Invoker {

    public static void main(String[] args) {

        MyClass myObject = new MyClass();

        Method[] methods = MyClass.class.getDeclaredMethods();

        for (Method method : methods) {

            if (method.isAnnotationPresent(Repeat.class)) {

                Repeat repeat = method.getAnnotation(Repeat.class);

                method.setAccessible(true);

                for (int i = 0; i < repeat.times(); i++) {

                    try {
                        if (method.getParameterCount() == 0) {
                            method.invoke(myObject);
                        } else if (method.getParameterTypes()[0] == String.class) {
                            method.invoke(myObject, "Пример текста");
                        } else if (method.getParameterTypes()[0] == int.class) {
                            method.invoke(myObject, 100);
                        }

                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                }
            }
        }
    }
}
