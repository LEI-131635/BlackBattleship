package iscteiul.ista.blackbattleship.selenium.membro2.pages;

import java.util.HashSet;
import java.util.Set;

/** Coordenadas públicas do tabuleiro e validação geométrica da frota visível. */
public final class BoardGeometry {
    private BoardGeometry() {}
    /** Coordenadas de base zero. */
    public record Cell(int row, int col) {}
    /** Devolve o alvo e as quatro células ortogonalmente adjacentes. */
    public static Set<Cell> cross(int row, int col) {
        return Set.of(new Cell(row,col), new Cell(row-1,col), new Cell(row+1,col),
                new Cell(row,col-1), new Cell(row,col+1));
    }
    /** Verifica se as 17 células podem formar cinco navios retos de tamanhos regulamentares.
     * Não identifica individualmente navios adjacentes quando o DOM não os distingue.
     */
    public static boolean validFleet(Set<Cell> cells) {
        return cells.size() == 17 && partition(new HashSet<>(cells), new int[]{5,4,3,3,2}, 0);
    }
    private static boolean partition(Set<Cell> left, int[] sizes, int index) {
        if (index == sizes.length) return left.isEmpty();
        for (Cell start : left) {
            for (int direction = 0; direction < 2; direction++) {
                Set<Cell> ship = new HashSet<>();
                for (int k = 0; k < sizes[index]; k++) {
                    ship.add(new Cell(start.row() + (direction == 0 ? k : 0),
                            start.col() + (direction == 1 ? k : 0)));
                }
                if (left.containsAll(ship)) {
                    Set<Cell> rest = new HashSet<>(left);
                    rest.removeAll(ship);
                    if (partition(rest, sizes, index + 1)) return true;
                }
            }
        }
        return false;
    }
}
