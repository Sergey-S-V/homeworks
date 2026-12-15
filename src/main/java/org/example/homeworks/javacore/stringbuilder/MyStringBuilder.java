package org.example.homeworks.javacore.stringbuilder;


public class MyStringBuilder {

    private char[] value;
    private int count;

    public MyStringBuilder() {
        this(16);
    }

    public MyStringBuilder(int capacity) {
        value = new char[capacity];
    }

    public MyStringBuilder(String str) {
        value = new char[str.length() + 16];
        append(str);
    }

    public MyStringBuilder append(String str) {
        if (str == null) {
            str = "null";
        }

        ensureCapacity(count + str.length());

        for (int i = 0; i < str.length(); i++) {
            value[count++] = str.charAt(i);
        }

        return this;
    }

    public MyStringBuilder append(char c) {
        ensureCapacity(count + 1);
        value[count++] = c;
        return this;
    }

    public MyStringBuilder delete(int start, int end) {
        if (start < 0 || start > count || end > count || start > end) {
            throw new StringIndexOutOfBoundsException();
        }

        System.arraycopy(value, end, value, start, count - end);
        count -= end - start;

        return this;
    }

    public MyStringBuilder insert(int index, String str) {
        if (index < 0 || index > count) {
            throw new StringIndexOutOfBoundsException();
        }

        ensureCapacity(count + str.length());

        System.arraycopy(value, index, value,
                index + str.length(), count - index);

        for (int i = 0; i < str.length(); i++) {
            value[index + i] = str.charAt(i);
        }

        count += str.length();

        return this;
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity > value.length) {
            value = java.util.Arrays.copyOf(
                    value, Math.max(value.length * 2, minCapacity)
            );
        }
    }

    public int length() {
        return count;
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }
}
