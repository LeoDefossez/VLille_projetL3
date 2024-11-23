package Vlille.util;

/**
 * A tuple with mutable elements
 * @param <T1> the type of the first element
 * @param <T2> the type of the second element
 */
public class MutableTuple<T1,T2> {
	
	/**
	 * the first element of the tuple
	 */
	private T1 first;
	
	/**
	 * the second element of the tuple
	 */
	private T2 second;
	
	/**
	 * Constructor of MutableTuple 
	 * @param first the first element of the tuple
	 * @param second the second element of the tuple
	 */
	public MutableTuple(T1 first, T2 second) {
		this.first = first;
		this.second = second;
	}
	
	/**
	 * Returns the first element of the tuple
	 * @return the first element of the tuple
	 */
	public T1 getFirst() {
		return this.first;
	}
	
	/**
	 * set a new first element in the tuple
	 * @param first the new fist element of the tuple
	 */
	public void setFirst(T1 first) {
		this.first = first;
	}
	
	/**
	 * Returns the second element of the tuple
	 * @return the second element of the tuple
	 */
	public T2 getSecond() {
		return this.second;
	}
	
	/**
	 * set a new second element in the tuple
	 * @param second the new second element of the tuple
	 */
	public void setSecond(T2 second) {
		this.second = second;
	}
}
