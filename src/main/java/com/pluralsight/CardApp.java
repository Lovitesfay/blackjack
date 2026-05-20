package com.pluralsight;

import java.util.Scanner;

public class CardApp {
    public static <hand> void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter player 1 name: ");
        String player1 = input.nextLine();

        System.out.print("Enter player 2 name: ");
        String player2 = input.nextLine();

        Deck deck = new Deck();
        deck.shuffle();

        Hand hand1 = new Hand();
        Hand hand2 = new Hand();

        // deal 2 cards each
        for (int i = 0; i < 2; i++) {
            hand1.deal(deck.deal());
            hand2.deal(deck.deal());
        }

        // display hands
        System.out.println("\n" + player1 + "'s Hand:");
        hand1.getValue();
        System.out.println("Total: " + hand1.getValue());

        System.out.println("\n" + player2 + "'s Hand:");
        hand2.getValue();
        System.out.println("Total: " + hand2.getValue());

        // determine winner
        int value1 = hand1.getValue();
        int value2 = hand2.getValue();

        System.out.println();

        if ((value1 > value2 && value1 <= 21) || value2 > 21) {
            System.out.println(player1 + " wins!");
        } else if ((value2 > value1 && value2 <= 21) || value1 > 21) {
            System.out.println(player2 + " wins!");
        } else {
            System.out.println("It's a tie!");
        }
    }
}
