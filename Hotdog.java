public class Hotdog {
    //Prints every possible hot dog combination and its price.
    //@return the total number of combinations generated
    public long printMenu() {

        // Base price of a dog in a bun (in cents)
        final int BASE_PRICE = 99;

        // Names of available toppings
        String[] toppings = {
            "Ketchup",
            "Mustard",
            "Chopped Onions",
            "Tomato Wedge",
            "Sweet Relish",
            "Sport Peppers",
            "Sauerkraut"
        };

        // Cost of each topping in cents
        int[] prices = {
            15,
            17,
            20,
            25,
            30,
            35,
            45
        };

        // Count of menu combinations
        long count = 0;

        // Loop through every binary combination
        for (int mask = 0; mask < (1 << toppings.length); mask++) {

            // Start each item with the base description
            String description = "Dog in Bun";

            // Start each item with the base price
            int totalPrice = BASE_PRICE;

            // Track whether a topping has already been printed
            boolean firstTopping = true;

            // Examine each topping position
            for (int i = 0; i < toppings.length; i++) {

                // Check if topping i is present
                if ((mask & (1 << i)) != 0) {

                    // Add "with" for the first topping
                    if (firstTopping) {
                        description += " with ";
                        firstTopping = false;
                    }
                    // Add commas for additional toppings
                    else {
                        description += ", ";
                    }

                    // Append topping name
                    description += toppings[i];

                    // Add topping price
                    totalPrice += prices[i];
                }
            }

            // Print combination number, description, and formatted price
            System.out.printf(
                "%3d %-80s $%d.%02d%n",
                count,
                description,
                totalPrice / 100,
                totalPrice % 100
            );

            // Increment count
            count++;
        }

        // Return total combinations
        return count;
    }
    public static void main( String [ ] args ) {
      Hotdog obj = new Hotdog( );
      long count = obj.printMenu( );
      assert count == 128;
   }
}