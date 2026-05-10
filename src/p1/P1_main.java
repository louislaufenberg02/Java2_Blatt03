package p1;
import java.util.*;

public class P1_main {
	public static void main(String[] args) {
		//Testausgabe Aufg. 3 Basic
		
//		// 5x5 Board erzeugen
//        Board board = new Board(5, 5);
//
//        // Queue für Startzellen
//        Queue<Cell> q = new ArrayDeque<>();
//
//        // Mittlere Zelle als Startzelle
//        q.add(board.getGrid()[2][2]);
//
//        // Leben ausbreiten
//        int steps = board.spreadLife(q);
//
//        // Ausgabe
//        board.printBoard();
//
//        System.out.println("Benötigte Schritte: " + steps);
		
		
//		//Testausgabe Aufg. 3 Advanced
//		
//		Board board = new Board(5, 5);
//
//		Queue<Cell> q = new ArrayDeque<>();
//
//        // Startzelle
//    	Cell start = board.getGrid()[2][2];
//
//        start.setAlive(true);
//        q.add(start);
//
//        int step = 1;
//
//        while (!q.isEmpty()) {
//
//            System.out.println("Schritt " + step + ":");
//            board.printBoard();
//            System.out.println();
//
//            int size = q.size();
//
//            for (int i = 0; i < size; i++) {
//
//                Cell current = q.poll();
//
//                Cell[] neighbors = {
//                    current.getNorth(),
//                    current.getSouth(),
//                    current.getEast(),
//                    current.getWest()
//                };
//
//                for (Cell neighbor : neighbors) {
//
//                    if (!neighbor.isAlive()) {
//
//                        neighbor.setAlive(true);
//                        q.add(neighbor);
//
//                    }
//                }
//            }
//
//            step++;
//        }
//
//        System.out.println("Alle Zellen leben.");
//        System.out.println("Benötigte Schritte: " + (step - 1));
		
		
		//Testausgabe Aufg. 4

        // Cell-Objekt
        Board board = new Board(3, 3);
        Cell cell = board.getGrid()[0][0];

        // Board-Objekt
        Board b = new Board(5, 5);

        // LinkedList-Objekt
        LinkedList<String> list = new LinkedList<>();


        // ClassInfo-Objekte erzeugen
        ClassInfo cellInfo = new ClassInfo(cell);
        ClassInfo boardInfo = new ClassInfo(b);
        ClassInfo listInfo = new ClassInfo(list);


        // ===== CELL =====
        System.out.println("=== CELL ===");

        System.out.println("Simple Name: "
                + cellInfo.getClassName());

        System.out.println("Full Name: "
                + cellInfo.getFullClassName());

        System.out.println("Package Name: "
                + cellInfo.getPackageName());

        System.out.println();


        // ===== BOARD =====
        System.out.println("=== BOARD ===");

        System.out.println("Simple Name: "
                + boardInfo.getClassName());

        System.out.println("Full Name: "
                + boardInfo.getFullClassName());

        System.out.println("Package Name: "
                + boardInfo.getPackageName());

        System.out.println();


        // ===== LINKEDLIST =====
        System.out.println("=== LINKEDLIST ===");

        System.out.println("Simple Name: "
                + listInfo.getClassName());

        System.out.println("Full Name: "
                + listInfo.getFullClassName());

        System.out.println("Package Name: "
                + listInfo.getPackageName());
		
	}
}
