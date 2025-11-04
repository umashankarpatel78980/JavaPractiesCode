package homeworkAjaysir;

public class StringMethod {
    public static void main(String[] args) {
        // Sample strings
        String str = "Hello World";
        String str2 = "hello world";
        String str3 = "  Java Programming  ";
        String str4 = "Hello,Java,World";

        // 1. charAt
        System.out.println("charAt: " + str.charAt(1)); // e

        // 2. length
        System.out.println("length: " + str.length()); // 11

        // 3. isEmpty
        System.out.println("isEmpty: " + str.isEmpty()); // false

        // 4. concat
        System.out.println("concat: " + str.concat("!!!")); // Hello World!!!

        // 5. substring
        System.out.println("substring: " + str.substring(6)); // World
        System.out.println("substring: " + str.substring(0, 5)); // Hello

        // 6. equals
        System.out.println("equals: " + str.equals(str2)); // false

        // 7. equalsIgnoreCase
        System.out.println("equalsIgnoreCase: " + str.equalsIgnoreCase(str2)); // true

        // 8. compareTo
        System.out.println("compareTo: " + str.compareTo(str2)); // -32

        // 9. compareToIgnoreCase
        System.out.println("compareToIgnoreCase: " + str.compareToIgnoreCase(str2)); // 0

        // 10. indexOf
        System.out.println("indexOf: " + str.indexOf('o')); // 4
        System.out.println("indexOf: " + str.indexOf("World")); // 6

        // 11. lastIndexOf
        System.out.println("lastIndexOf: " + str.lastIndexOf('o')); // 7

        // 12. toUpperCase
        System.out.println("toUpperCase: " + str.toUpperCase()); // HELLO WORLD

        // 13. toLowerCase
        System.out.println("toLowerCase: " + str.toLowerCase()); // hello world

        // 14. trim
        System.out.println("trim: " + str3.trim()); // Java Programming

        // 15. replace
        System.out.println("replace: " + str.replace('o', 'x')); // Hellx Wxrld

        // 16. replaceAll
        System.out.println("replaceAll: " + str.replaceAll("World", "Java")); // Hello Java

        // 17. startsWith
        System.out.println("startsWith: " + str.startsWith("Hello")); // true

        // 18. endsWith
        System.out.println("endsWith: " + str.endsWith("World")); // true

        // 19. contains
        System.out.println("contains: " + str.contains("World")); // true

        // 20. split
        String[] parts = str4.split(",");
        System.out.println("split:");
        for (String part : parts) {
            System.out.println(part); // Hello, Java, World
        }

        // 21. toCharArray
        char[] chars = str.toCharArray();
        System.out.println("toCharArray:");
        for (char c : chars) {
            System.out.print(c + " "); // H e l l o   W o r l d
        }
        System.out.println();

        // 22. format
        System.out.println("format: " + String.format("Hello, %s!", "Java")); // Hello, Java!

        // 23. matches
        System.out.println("matches: " + str.matches(".*World")); // true

        // 24. intern
        System.out.println("intern: " + str.intern()); // Hello World

        // 25. hashCode
        System.out.println("hashCode: " + str.hashCode());

        // 26. regionMatches
        System.out.println("regionMatches: " + str.regionMatches(6, "World", 0, 5)); // true

        // 27. getBytes
        byte[] bytes = str.getBytes();
        System.out.println("getBytes:");
        for (byte b : bytes) {
            System.out.print(b + " ");
        }
        System.out.println();

        // 28. valueOf
        int num = 42;
        System.out.println("valueOf: " + String.valueOf(num)); // 42

        // 29. subSequence
        System.out.println("subSequence: " + str.subSequence(0, 5)); // Hello

        // 30. compareToIgnoreCase
        System.out.println("compareToIgnoreCase: " + str.compareToIgnoreCase("HELLO WORLD")); // 0

        // 31. contentEquals
        System.out.println("contentEquals: " + str.contentEquals("Hello World")); // true

        // 32. split with limit
        String[] limitedParts = str4.split(",", 2);
        System.out.println("split with limit:");
        for (String part : limitedParts) {
            System.out.println(part);
        }

        // 33. startsWith (offset)
        System.out.println("startsWith offset: " + str.startsWith("World", 6)); // true

        // 34. regionMatches ignore case
        System.out.println("regionMatches ignore case: " + str.regionMatches(true, 6, "world", 0, 5)); // true

        // 35. lastIndexOf (substring)
        System.out.println("lastIndexOf substring: " + str.lastIndexOf("lo")); // 3

        // 36. split (regex)
        String[] regexSplit = str.split("\\s");
        System.out.println("split regex:");
        for (String s : regexSplit) {
            System.out.println(s);
        }

        // 37. charAt in loop
        System.out.print("Characters in string: ");
        for (int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();

        // 38. replaceFirst
        System.out.println("replaceFirst: " + str.replaceFirst("o", "X")); // HellX World

        // 39. isEmpty (on empty string)
        String emptyStr = "";
        System.out.println("isEmpty on empty: " + emptyStr.isEmpty()); // true

        // 40. getChars
        char[] dst = new char[5];
        str.getChars(0, 5, dst, 0);
        System.out.print("getChars: ");
        System.out.println(dst); // Hello
    }
}
