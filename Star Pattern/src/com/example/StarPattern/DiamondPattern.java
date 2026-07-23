package com.example.StarPattern;

public class DiamondPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		for(int i=1;i<=n;i++) {
			for(int j=i;j<n;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for(int i=1;i<=n;i++) {
			for(int j = 1;j<=i;j++) {
				System.out.print(" ");
			}
			for(int k = 1 ; k<2*n-2*i+1;k++) {
				System.out.print("*");
			}
			
			System.out.println();
		}
		

	}

}
