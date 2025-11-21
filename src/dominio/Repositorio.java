package dominio;

import java.util.*;

public class Repositorio<T> {
	private List<T> array = new ArrayList<>();
	
	public void add(T item) {
		array.add(item);
	}
	
	public void remove(T object) {
		array.remove(object);
	}
		
	public T get(int index) {
		return array.get(index);
	}
	
	public int search(T object) {
		for (int i = 0; i < array.size(); i++) {
			if(array.get(i).equals(object)) {
				return i;
			}
		}
		return -1;
	}
	
	public boolean contains(T object) {
		return array.contains(object);
	}
	
	public int indexOf(T object) {
		return array.indexOf(object);
	}
	
	public int size() {
		return array.size();
	}
}
