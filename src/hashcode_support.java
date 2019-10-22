package net.jqwik.api.support;

import java.util.Arrays;

public class HashCodeSupport {
	public static int hash(Object first) { return Arrays.hashCode(new Object[] {first}); }
	public static int hash(Object first, Object second) { return Arrays.hashCode(new Object[] {first, second}); }
	public static int hash(Object first, Object second, Object third) { return Arrays.hashCode(new Object[] {first, second, third}); }
	public static int hash(Object first, Object second, Object third, Object fourth) { return Arrays.hashCode(new Object[] {first, second, third, fourth}); }
	public static int hash(Object first, Object second, Object third, Object fourth, Object fifth) { return Arrays.hashCode(new Object[] {first, second, third, fourth, fifth}); }
	public static int hash(Object first, Object second, Object third, Object fourth, Object fifth, Object sixth) { return Arrays.hashCode(new Object[] {first, second, third, fourth, fifth, sixth}); }
	public static int hash(Object first, Object second, Object third, Object fourth, Object fifth, Object sixth, Object seventh) { return Arrays.hashCode(new Object[] {first, second, third, fourth, fifth, sixth, seventh}); }
	public static int hash(Object first, Object second, Object third, Object fourth, Object fifth, Object sixth, Object seventh, Object eighth) { return Arrays.hashCode(new Object[] {first, second, third, fourth, fifth, sixth, seventh, eighth}); }
}
