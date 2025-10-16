

package TheDungeonGame;

/*
 Project Name: Chapter1_Challenge_1_3
 File Name: DungeonGame.java
 Description: A simple text-based dungeon game that demonstrates decisions, repetition,
              random events, and user interaction.
 Author: Musa Hussein
 Date: October 2025
*/

import java.util.Random;
import java.util.Scanner;

public class DungeonGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        int health = 100; // Player starts with 100 health
        int rooms = 5;    // Total number of rooms in the dungeon

        System.out.println("🏰 Welcome to the Dungeon Game!");
        System.out.println("You enter the dark dungeon with 100 health.");
        System.out.println("Survive through all 5 rooms to win!\n");

        // Loop through each of the 5 rooms
        for (int room = 1; room <= rooms; room++) {
            System.out.println("----------");
            System.out.println("Entering Room " + room + "...");

            // Generate a random event (1 to 3)
            int event = rand.nextInt(3) + 1;

            // Handle the event using a switch statement
            switch (event) {
                case 1: // Trap
                    System.out.println("💀 A trap! You stepped on spikes!");
                    health -= 20;
                    break;

                case 2: // Healing potion
                    System.out.println("🧪 You found a healing potion!");
                    health += 15;
                    if (health > 100) {
                        health = 100; // Health cannot exceed 100
                    }
                    break;

                case 3: // Monster encounter
                    System.out.println("👹 A monster appears!");
                    int monsterNumber = rand.nextInt(5) + 1; // random number 1–5
                    int guess;

                    // Keep asking until player guesses correctly
                    do {
                        System.out.print("Guess the monster's weak spot (1–5): ");
                        guess = input.nextInt();

                        if (guess != monsterNumber) {
                            System.out.println("❌ Wrong guess! Try again...");
                        }

                    } while (guess != monsterNumber);

                    System.out.println("🎯 You hit the monster’s weak spot! It’s defeated!");
                    break;
            }

            // Check player's health after each room
            System.out.println("❤️ Your current health: " + health);

            if (health <= 0) {
                System.out.println("\n☠️ You have been defeated in the dungeon...");
                System.out.println("Game Over!");
                break; // Exit loop early if player dies
            }

            System.out.println(); // spacing between rooms
        }

        // Victory message if player survives all rooms
        if (health > 0) {
            System.out.println("🏆 Congratulations! You survived all " + rooms + " rooms!");
            System.out.println("Your final health: " + health);
        }

        input.close();
    }
}

