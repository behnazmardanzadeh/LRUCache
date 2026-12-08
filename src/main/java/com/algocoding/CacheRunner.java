package com.algocoding;

public class CacheRunner {
    public static void main(String[] args) {
        LRUCache<Integer, String> cache = new LRUCache<>(10);
        cache.put(1, "one");
        cache.put(2, "two");
        cache.put(3, "three");
        cache.put(4, "four");
        cache.put(5, "five");
        cache.put(6, "six");
        cache.put(7, "seven");
        cache.put(8, "eight");
        cache.put(9, "nine");
        cache.put(10, "ten");
        cache.put(11, "eleven");
        cache.put(12, "twelve");
        cache.put(13, "thirteen");
        cache.put(14, "fourteen");
        cache.put(15, "fifteen");
        cache.put(16, "sixteen");
        cache.put(17, "seventeen");
        cache.put(18, "eighteen");
        cache.put(19, "nineteen");
        cache.put(20, "twenty");
        cache.put(21, "twenty one");
        cache.put(22, "twenty two");
        cache.put(23, "twenty three");
        cache.put(24, "twenty four");
        cache.put(25, "twenty five");
        cache.put(26, "twenty six");
        cache.put(27, "twenty seven");
        cache.put(28, "twenty eight");
        cache.put(29, "twenty nine");
        cache.put(30, "thirty");

        String value = cache.get(30);
        System.out.printf("%n%s%n",value);
    }
}