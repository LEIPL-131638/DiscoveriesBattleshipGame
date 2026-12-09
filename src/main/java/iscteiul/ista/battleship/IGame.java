/**
 *
 */
package iscteiul.ista.battleship;

import java.util.List;

/**
 * Interface that defines the contract for the Battleship game.
 * Contains the main methods for game mechanics, such as firing
 * and getting match statistics.
 */
/**
 * Interface que define as operações disponíveis durante um jogo
 * de Batalha Naval.
 */
public interface IGame {

    /**
     * Fires a shot at a specific position on the opponent's board.
     *
     * @param pos The position (coordinates) where the shot will be fired.
     * @return The hit ship, or null if the shot missed.
     */

    /**
     * Efetua um disparo numa determinada posição do tabuleiro.
     *
     * @param pos posição onde o disparo será efetuado
     * @return o navio atingido pelo disparo, ou {@code null} caso
     *         não tenha sido atingido nenhum navio
     */
    IShip fire(IPosition pos);

    /**
     * Obtém a lista de posições onde já foram efetuados disparos.
     *
     * @return lista de posições dos disparos efetuados
     */

    /**
     * Gets the history of all shots fired.
     *
     * @return A list containing the positions of all shots.
     */
    List<IPosition> getShots();

    /**
     * Returns the number of repeated shots (at the same position).
     *
     * @return The number of repeated shots.
     */
    /**
     * Obtém o número de disparos repetidos efetuados pelo jogador.
     *
     * @return número de disparos repetidos
     */
    int getRepeatedShots();

    /**
     * Returns the number of invalid shots (e.g., out of bounds).
     *
     * @return The number of invalid shots.
     */
    /**
     * Obtém o número de disparos inválidos efetuados pelo jogador.
     *
     * @return número de disparos inválidos
     */
    int getInvalidShots();

    /**
     * Returns the number of successful shots that hit a ship.
     *
     * @return The number of hits.
     */
    /**
     * Obtém o número total de navios atingidos.
     *
     * @return número de acertos
     */
    int getHits();

    /**
     * Returns the number of ships that have been completely sunk.
     *
     * @return The number of sunk ships.
     */
    /**
     * Obtém o número de navios que foram afundados.
     *
     * @return número de navios afundados
     */
    int getSunkShips();

    /**
     * Returns the number of ships still surviving in the fleet.
     *
     * @return The number of remaining ships.
     */
    /**
     * Obtém o número de navios que ainda permanecem na frota.
     *
     * @return número de navios restantes
     */
    int getRemainingShips();

    /**
     * Prints the list of valid shots fired so far to the console.
    */

    /**
     * Imprime no terminal as posições onde é válido efetuar um disparo.
     */
    void printValidShots();

    /**
     * Prints the current state of the fleet to the console.
     */
    /**
     * Imprime no terminal a informação relativa à frota de navios.
     */
    void printFleet();
}
