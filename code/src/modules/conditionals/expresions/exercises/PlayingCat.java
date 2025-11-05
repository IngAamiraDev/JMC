package modules.conditionals.expresions.exercises;

/**
 * Class: PlayingCat
 * Author: IngAamira
 *
 * Description:
 *     This class defines the logic to determine whether a cat is playing
 *     based on the temperature and whether it is summer.
 *
 * Rules:
 *     - Cats play if the temperature is between 25°C and 35°C (inclusive).
 *     - During summer, the upper limit extends to 45°C (inclusive).
 *
 * Example evaluations:
 *     isCatPlaying(true, 10)  → false (too cold)
 *     isCatPlaying(false, 36) → false (above normal range)
 *     isCatPlaying(false, 35) → true  (within normal range)
 *
 * Notes:
 *     - Method returns true if the cat is playing, false otherwise.
 *     - Uses a ternary operator for concise condition handling.
 *
 * Review Summary:
 *     Correct conditional logic
 *     Compact and efficient code
 *     Clear separation of conditions
 */
public class PlayingCat {

    public static void main(String[] args) {
        System.out.println(isCatPlaying(true, 10));   // Expected: false
        System.out.println(isCatPlaying(false, 36));  // Expected: false
        System.out.println(isCatPlaying(false, 35));  // Expected: true
        System.out.println(isCatPlaying(true, 40));   // Expected: true (summer mode)
    }

    /**
     * Determines if the cat is playing based on temperature and season.
     *
     * @param summer      indicates if it is summer
     * @param temperature the current temperature in degrees Celsius
     * @return true if the cat is playing, false otherwise
     */
    public static boolean isCatPlaying(boolean summer, int temperature) {
        // Determine the upper limit depending on the season
        int upperLimit = summer ? 45 : 35;

        // Check if the temperature falls within the allowed range
        return temperature >= 25 && temperature <= upperLimit;
    }
}
