package p1;
import java.util.*;

public interface Locatable {
	//Abstrakte Methoden mit Cell-return
	Cell getNorth();
	Cell getSouth();
	Cell getEast();
	Cell getWest();
}
