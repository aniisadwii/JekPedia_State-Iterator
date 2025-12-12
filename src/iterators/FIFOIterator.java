package iterators;

import java.util.ArrayList;

public class FIFOIterator<T> implements Iterator<T> {
	private ArrayList<T> list;
	private int currentIdx;

	public FIFOIterator(ArrayList<T> list) {
		super();
		this.list = list;
		this.currentIdx = 0;
	}

	@Override
	public T getNext() {
		if(hasNext()) {
			return list.get(currentIdx++);
		}
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean hasNext() {
		// TODO Auto-generated method stub
		return currentIdx < list.size();
	}

}
