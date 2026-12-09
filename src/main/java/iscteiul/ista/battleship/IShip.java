/**
 *
 */
package iscteiul.ista.battleship;

/**
 * Representa um navio no jogo de Batalha Naval.
 * <p>
 * Um navio possui uma categoria, um tamanho, uma orientação e um
 * conjunto de posições que ocupa no tabuleiro. A interface permite
 * também verificar o seu estado, a sua localização e a proximidade
 * relativamente a outras posições ou navios.
 * </p>
 *
 * @author fba
 */

import java.util.List;

/**
 * Defines the contract for a ship in the Discoveries Battleship Game.
 *
 * <p>A ship has a category, size, position, and bearing. It also
 * provides operations to determine its location on the board,
 * proximity to other ships, and whether it is still floating.</p>
 */
/**
 * Interface que representa um navio no jogo de Batalha Naval.
 */
public interface IShip {

    /**
     * Returns the category of the ship.
     *
     * @return the category of the ship
     */

    /**
     * Obtém a categoria do navio.
     *
     * @return categoria do navio
     */
    String getCategory();

    /**
     * Returns the size of the ship.
     *
     * @return the number of positions occupied by the ship
     */
    /**
     * Obtém o tamanho do navio, correspondente ao número de posições
     * que este ocupa no tabuleiro.
     *
     * @return tamanho do navio
     */
    Integer getSize();

    /**
     * Obtém todas as posições ocupadas pelo navio.
     *
     * @return lista de posições ocupadas pelo navio
     */
    /**
     * Returns all positions occupied by the ship.
     *
     * @return the list of positions occupied by the ship
     */
    List<IPosition> getPositions();

    /**
     * Returns the main position of the ship.
     *
     * @return the position of the ship
     */
    /**
     * Obtém uma posição ocupada pelo navio.
     *
     * @return uma posição do navio
     */
    IPosition getPosition();

    /**
     * Obtém a orientação do navio no tabuleiro.
     *
     * @return orientação do navio
     */
    /**
     * Returns the bearing of the ship.
     *
     * @return the ship's bearing
     */
    Compass getBearing();

    /**
     * Checks whether the ship is still floating.
     *
     * @return {@code true} if the ship is still floating, otherwise {@code false}
     */
    /**
     * Verifica se o navio ainda está a flutuar, ou seja, se ainda
     * possui pelo menos uma posição que não foi atingida.
     *
     * @return {@code true} se o navio ainda estiver a flutuar;
     *         {@code false} se estiver afundado
     */
    boolean stillFloating();

    /**
     * Obtém a posição da extremidade superior do navio.
     *
     * @return índice da posição mais acima ocupada pelo navio
     */
    /**
     * Returns the topmost row occupied by the ship.
     *
     * @return the topmost row occupied by the ship
     */
    int getTopMostPos();

    /**
     * Obtém a posição da extremidade inferior do navio.
     *
     * @return índice da posição mais abaixo ocupada pelo navio
     */
    /**
     * Returns the bottommost row occupied by the ship.
     *
     * @return the bottommost row occupied by the ship
     */
    int getBottomMostPos();

    /**
     * Obtém a posição da extremidade esquerda do navio.
     *
     * @return índice da posição mais à esquerda ocupada pelo navio
     */
    /**
     * Returns the leftmost column occupied by the ship.
     *
     * @return the leftmost column occupied by the ship
     */
    int getLeftMostPos();

    /**
     * Obtém a posição da extremidade direita do navio.
     *
     * @return índice da posição mais à direita ocupada pelo navio
     */
    /**
     * Returns the rightmost column occupied by the ship.
     *
     * @return the rightmost column occupied by the ship
     */
    int getRightMostPos();

    /**
     * Verifica se o navio ocupa uma determinada posição.
     *
     * @param pos posição a verificar
     * @return {@code true} se o navio ocupar a posição;
     *         {@code false} caso contrário
     */
    /**
     * Checks whether the ship occupies the specified position.
     *
     * @param pos the position to check
     * @return {@code true} if the ship occupies the position, otherwise {@code false}
     */
    boolean occupies(IPosition pos);

    /**
     * Verifica se este navio está demasiado próximo de outro navio.
     *
     * @param other outro navio a verificar
     * @return {@code true} se os navios estiverem demasiado próximos;
     *         {@code false} caso contrário
     */
    /**
     * Checks whether this ship is too close to another ship.
     *
     * @param other the other ship to check
     * @return {@code true} if the ships are too close, otherwise {@code false}
     */
    boolean tooCloseTo(IShip other);

    /**
     * Verifica se este navio está demasiado próximo de uma determinada
     * posição.
     *
     * @param pos posição a verificar
     * @return {@code true} se o navio estiver demasiado próximo da posição;
     *         {@code false} caso contrário
     */
    /**
     * Checks whether the ship is too close to the specified position.
     *
     * @param pos the position to check
     * @return {@code true} if the ship is too close, otherwise {@code false}
     */
    boolean tooCloseTo(IPosition pos);

    /**
     * Efetua um disparo numa posição ocupada pelo navio.
     *
     * @param pos posição onde o disparo será efetuado
     */
    /**
     * Shoots at the specified position of the ship.
     *
     * @param pos the position being shot
     */
    void shoot(IPosition pos);
}
