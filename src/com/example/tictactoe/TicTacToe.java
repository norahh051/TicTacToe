package com.example.tictactoe;
import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
	//private static char[][] board = new char[3][3];
	private static Scanner scanner = new Scanner(System.in);
	private static Random random = new Random();
	//private static char humanPlayer = 'X';
	private static char computerPlayer = 'O';
	private static boolean gameOver = false;
	
	public static void main(String[] args) {
		char[][] board = new char[3][3];
		char humanPlayer = 'X';
		for (int row = 0; row < board.length; row++) {
			for (int col = 0; col < board[row].length; col++) {
				board[row][col] = ' ';
			}
		}
		
		while(!gameOver) {
			printBoard(board);
			System.out.println("mesage for player"); 
			int row = scanner.nextInt();
			int col = scanner.nextInt();
			
			if (board[row][col] == ' ') {
				board[row][col] = humanPlayer;
				gameOver = checkWin(board, humanPlayer);
			}
		}
	}
	
	private static void initializeBoard() {
		
	}
	
	private static void printBoard(char[][] board) {
		
	}
	
	private static void playerMove() {
		
	}
	
	private static void computerMove() {
		
	}
	
	private static boolean gameOver() {
		return false;
	}
	
	private static boolean checkWin(char[][] board, char humanPlayer) {
		return false;
	}
	
	private static boolean fullBoard() {
		return false;
	}

}
