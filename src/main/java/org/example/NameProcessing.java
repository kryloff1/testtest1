package org.example;

public class NameProcessing {
    public static void main(String[] args) {
        String[] names = {"alice", "BOB", " Charlie ", "david123", "Eva", "FRANK", "", "grace"};
        int validCount = 0;
        for (int i = 0; i < names.length; i++) {
            String name = names[i].trim();
            if (name.isEmpty()) {
                System.out.println("(Пустое имя пропущено)");
                continue;
            }
            names[i] = name.substring(0, 1).toUpperCase()
                    + name.substring(1).toLowerCase();
            boolean hasDigit = false;
            for (int j = 0; j < name.length(); j++) {
                char ch = name.charAt(j);
                if (Character.isDigit(ch)) {
                    hasDigit = true;
                }
            }
            if (hasDigit) {
                System.out.println(name + " - ОШИБКА: содержит цифры");
            } else {
                System.out.println(names[i] + " - OK");
                validCount++;
            }


        }
        System.out.println("Валидных имен: " + validCount);

    }

}


