package concert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EmptyStackException;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.UnaryOperator;

public class Stack<E> {
	private Object[] elements;
	private int size = 0;
	private static final int DEFAULT_INITIAL_CAPACITY = 16;

	public Stack() {
		elements = new Object[DEFAULT_INITIAL_CAPACITY];
	}

	public void push(Object e) {
		ensureCapacity();
		elements[size++] = e;
	}

	public E pop() {
		if (size == 0) throw new EmptyStackException();
		@SuppressWarnings("unchecked") E result =
				(E) elements[--size];
		elements[size] = null;
		return result;
	}

	public boolean isEmpty() {
		return size == 0;
	}

	private void ensureCapacity() {
		if (elements.length == size) {
			elements = Arrays.copyOf(elements, 2 * size + 1);
		}
	}

	public  static <E> Set<E> union(Set<E> s1, Set<E> s2) {
		Set<E> result = new HashSet<>(s1);
		result.addAll(s2);
		return result;
	}

	// Generic singleton factory method
	private static UnaryOperator<Object> IDENTIFY_FN = (t) -> t;

	@SuppressWarnings("unchecked")
	public static<T> UnaryOperator<T> identityFunction() {
		return (UnaryOperator<T>) IDENTIFY_FN;
	}

	public static<E extends Comparable<E>> E max(Collection<E> c) {
		if (c.isEmpty()) {
			throw new IllegalArgumentException("Empty collection");
		}
		E result = null;
		for (E e: c) {
			if (result == null || e.compareTo(result) > 0) {
				result = Objects.requireNonNull(e);
			}
		}
		return result;
	}

	public static void main(String[] args){
		Stack<String> stack = new Stack();
		stack.push("Hello");
		stack.push("Guitar");
		stack.push("23");
		while (!stack.isEmpty()) {
			System.out.println(stack.pop().toUpperCase());
		}
		System.out.println();
		Set<String> guys = Set.of("Tom", "Dick", "Harry");
		Set<String> stooges = Set.of("Larry", "Moe", "Curly");
		Set<String> aficio = union(guys, stooges);
		System.out.println(aficio);

		String[] strs = {"Jule", "Money", "nylon"};
		UnaryOperator<String> sameString = identityFunction();
		for (String s: strs) {
			System.out.println(sameString.apply(s));
		}

		Number[] numbers = {1, 2.0, 3.4};
		UnaryOperator<Number> sameNumber = identityFunction();
		for (Number n: numbers) {
			System.out.println(sameNumber.apply(n));
		}

		List<String> strsAnother = new ArrayList<>(List.of("hello", "world", "john", "monday"));
		String maxStr = Stack.max(strsAnother);
		System.out.println(maxStr);

	}
}
