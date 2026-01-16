package org.example;

import java.lang.reflect.Array;
import java.lang.reflect.Field;


class Document {
    int number = 123654;
    String ser = "UA";

    public Document() {
    }
}

class Person {
    int name = 111;
    String surname = "Hello";
    Document doc = new Document();
    int[] array = new int[] {1, 2, 3, 4, 5};
}

public class App2 {
    public static void main(String[] args) throws IllegalAccessException {
        Person person = new Person();

        String jsonPerson = getStringValue(person);

        System.out.println(jsonPerson);
    }

    static String getStringValue(Object value) throws IllegalAccessException{

        if (value == null) return "null";

        if (value instanceof String) {
            return "\"" + value + "\"";
        }
        if (value instanceof Number || value instanceof Boolean) {
            return value.toString();
        }

        StringBuilder sb = new StringBuilder();

        if (value.getClass().isArray()) {
            sb.append("[");
            int len = Array.getLength(value);
            for (int i = 0; i < len; i++) {
                Object element = Array.get(value, i);
                sb.append(getStringValue(element));
                if (i < len - 1) sb.append(", ");
            }
            sb.append("]");
            return sb.toString();
        }

        sb.append("{");
        Class<?> cls = value.getClass();
        Field[] fields = cls.getDeclaredFields();
        int i = 1;
        for (Field field : fields) {

            field.setAccessible(true);
            Object curValue = field.get(value);

            sb.append("\"").append(field.getName()).append("\": ");
            sb.append(getStringValue(curValue));

            if (i < fields.length) sb.append(", ");
            i++;
        }
        sb.append("}");
        return sb.toString();

    }


}
