package queue;
import java.util.Comparator;

public class Desc implements Comparator{
	
	public int compare(Object arg1,Object arg2) {
		return (Integer)arg2-(Integer)arg1;
	}
	
}
