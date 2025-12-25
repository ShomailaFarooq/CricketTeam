package com.demo.test;

import java.util.Scanner;

import com.demo.exceptions.TeamNotFormedException;
import com.demo.service.Service;
import com.demo.service.ServiceImpl;



public class TestMain {
	

		//Driver function to check if all methods of view are working correctly
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int factory=1;
			Service ss=new ServiceImpl(factory);
			
			
			int choice = 0;
			do {
				System.out.println("Please select action you want to perform:");
				System.out.println("1. Add players to repository\n2.Form Team\n3.Exit");
				System.out.println("Enter your choice => ");
				choice = sc.nextInt();
				switch(choice)
				{
					//Case for adding members
					case 1:
						System.out.println("Enter number of players that you would like to add => ");
						int num=sc.nextInt();
					
						ss.addData(num);
						
						break;
					
					//Case to display team
					case 2:
					try {
						ss.displayTeam();
					} catch (TeamNotFormedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
						break;
					
					//Case to exit
					case 3:
						System.out.println("Thank you for visiting!");
						sc.close();
						break;
			
			        //Case when no option matches
			        default:
				        System.out.println("Invalid choice! Please enter valid choice!");
				         break;
				}
                }while(choice!=3);
           }
	}
