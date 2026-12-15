package org.example.homeworks.javacore.stringbuilder;


import java.util.Arrays;
import java.util.Stack;

public class MyStringBuilder {

    private char[] value;
    private int count;
    private final Stack<char[]> snapshots = new Stack<>(); // т.к. задание про паттерн, а не эффективность, то храню всё предыдущее значение целиком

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
        saveSnapshot();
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
        saveSnapshot();
        ensureCapacity(count + 1);
        value[count++] = c;
        return this;
    }

    public MyStringBuilder delete(int start, int end) {
        if (start < 0 || start > count || end > count || start > end) {
            throw new StringIndexOutOfBoundsException();
        }
        saveSnapshot();

        System.arraycopy(value, end, value, start, count - end);
        count -= end - start;

        return this;
    }

    public MyStringBuilder insert(int index, String str) {
        if (index < 0 || index > count) {
            throw new StringIndexOutOfBoundsException();
        }
        saveSnapshot();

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
            value = Arrays.copyOf(
                    value, Math.max(value.length * 2, minCapacity)
            );
        }
    }

    public int length() {
        return count;
    }

    public MyStringBuilder undo() {
        if (snapshots.isEmpty()) {
            return this;
        }
        value = snapshots.pop();
        count = value.length;

        return this;
    }

    private void saveSnapshot() {
        snapshots.push(Arrays.copyOf(value, count));
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }
}
