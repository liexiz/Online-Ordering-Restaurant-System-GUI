package Project2;
import java.io.Serializable;
public class Node implements Serializable{
	
	private OnlineOrder data;
	private Node next;


 public Node(OnlineOrder obj) {
	 data = obj;
	 next = null;
 }



 public void setNext(Node nextPtr) {
		next = nextPtr;
	}

public Node getNext() {
	return next;
}


public void setData(OnlineOrder obj) {
	data = obj;
	
	

}

public OnlineOrder getData() {
	return data;
}




}
