package org.java.java17.text_blocks;

public class TextBlocks {

    public static void main(String[] args) {


        String name = "Sean Kennedy";
        String textBlock = """
                Sean Kennedy""";
        System.out.println(name == textBlock);

        String sBookTitle1 = "Java\nMemory\nManagement\n";
        String tBookTitle = """
                Java
                Memory
                Management
                """;
        System.out.println(sBookTitle1 == tBookTitle);
        jsonTraditionalStyle();
        jsonTextBlock();

    }

    public static void jsonTraditionalStyle () {
        String text = "{\n" +
                " \"name\": \"Jane Doe\", \n" +
                " \"age\": 23, \n" +
                " \"address\": \"Main street, Dublin\"\n" +
                "}";
        System.out.println(text);
    }

    public static void jsonTextBlock() {
        String text = """
                {
                "name": "Jane Doe",
                "age" : 23,
                "address" : "Main Street Dublin"
                }
                """;
        System.out.println(text);
    }
}
