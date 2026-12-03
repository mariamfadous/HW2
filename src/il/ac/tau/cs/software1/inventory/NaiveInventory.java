package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] collArr;
	private int count;

 
	public NaiveInventory() {
		collArr = new Collectible[INITIAL_CAPACITY];
		count = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if ( count == collArr.length){
			Collectible[] temp = new Collectible[collArr.length * 2];
			for (int i = 0 ; i < count; i++){
				temp[i] = collArr[i];
			}
			collArr = temp;
		}
		collArr[count] = collectible;
		count++;
	}


	@Override
	public float getTotalWeight() {
		float sum = 0;
		for( int i = 0; i < count; i++){
			sum += collArr[i].getWeight();
		}
		return sum;
	}

	@Override
	public int getCurrentCount() {
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		// TODO: implement
		return collArr;
	}
}
