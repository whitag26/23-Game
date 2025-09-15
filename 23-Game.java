package _23_Game;

import java.util.Scanner;

public class _23_Game {
	public static void main(String[] args) {
		System.out.println("Welcome to The 23 Game!"
				+ "\nEach turn you will pick a number between 1-4, and that number will be added to the total."
				+ "\nThe player who adds the number that makes the total 23 or higher, loses.");

		Scanner sc = new Scanner(System.in);
		String playAgain;
		playAgain = ("y");

		while(playAgain.equalsIgnoreCase("y")) {
			int total = 0;
			int addNum = 0;

			System.out.print("\nWhat mode would you like to play? (easy or hard): ");
			String mode = sc.nextLine();

			System.out.print("\nDo you want to go first or second? (enter 1 or 2): ");
			int initialTurn = sc.nextInt();
			String turn = ("");

			if(mode.equals("easy")) {

				if(initialTurn == 1) {
					turn = "Player";
					System.out.println("\n" + turn + "'s Turn");
					System.out.print("How many chips do you want to add (1-4): ");
					addNum = sc.nextInt();
					total += addNum;
					System.out.println("The total is " + total);
					turn = "Computer";

				}
				else {
					turn = "Computer";
					System.out.println("\n" + turn + "'s Turn");
					addNum = (int) (Math.random() * (4 - 1 + 1) + 1);
					total += addNum;
					System.out.println("The computer added " + addNum + " chips");
					System.out.println("The total is " + total);
					turn = "Player";
				}


				while(total < 23) {
					if(turn.equals("Player") && total < 23) {
						System.out.println("\n" + turn + "'s Turn");
						System.out.print("How many chips do you want to add (1-4): ");
						addNum = sc.nextInt();
						total += addNum;
						System.out.println("The total is " + total);
						turn = "Computer";
					}

					if(turn.equals("Computer") && total < 23) {
						System.out.println("\n" + turn + "'s Turn");
						addNum = (int) (Math.random() * (4 - 1 + 1) + 1);
						total += addNum;
						System.out.println("The computer added " + addNum + " chips");
						System.out.println("The total is " + total);
						turn = "Player";
					}

				}
			}


			if(mode.equals("hard")) {
				if(initialTurn == 1) {
					turn = "Player";
					System.out.println("\n" + turn + "'s Turn");
					System.out.print("How many chips do you want to add (1-4): ");
					addNum = sc.nextInt();
					total += addNum;
					System.out.println("The total is " + total);
					turn = "Computer";

				}
				else {
					turn = "Computer";
					System.out.println("\n" + turn + "'s Turn");
					addNum = 2;
					total += addNum;
					System.out.println("The computer added " + addNum + " chips");
					System.out.println("The total is " + total);
					turn = "Player";
				}


				while(total < 23) {
					if(turn.equals("Player") && total < 23) {
						System.out.println("\n" + turn + "'s Turn");
						System.out.print("How many chips do you want to add (1-4): ");
						addNum = sc.nextInt();
						total += addNum;
						System.out.println("The total is " + total);
						turn = "Computer";
					}

					if(turn.equals("Computer") && total < 23) {
						System.out.println("\n" + turn + "'s Turn");
						if(((total + 1) % 5) == 2) {
							addNum = 1;
						}
						else if(((total + 2) % 5) == 2) {
							addNum = 2;
						}
						else if(((total + 3) % 5) == 2) {
							addNum = 3;
						}
						else if(((total + 4) % 5) == 2) {
							addNum = 4;
						}
						total += addNum;
						System.out.println("The computer added " + addNum + " chips");
						System.out.println("The total is " + total);
						turn = "Player";
					}


				}
				
			}
			if(turn == "Player") {
				System.out.println("\nCongratulations! You won!");
			}
			else {
				System.out.println("\nSeems like you lost... Better luck next time");
			}

			System.out.print("\nWould you like to play again? (Y/N): ");
			sc.nextLine();
			playAgain = sc.nextLine();
		}

	}
}
