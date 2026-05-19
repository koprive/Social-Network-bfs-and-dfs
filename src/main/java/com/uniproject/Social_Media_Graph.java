package com.uniproject;
import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;


public class Social_Media_Graph {
    public static void main(String[] args) {

        Social_Media_Network network = new Social_Media_Network();
        Scanner sc = new Scanner(System.in);
        network.initializeDefaultNetwork();
        ArrayList<Integer> friends_list = new ArrayList<>();
        System.out.println("Choose your username: ");
        String name = sc.nextLine();
        int num_of_friends = 0;
        String input;
        while (true) {
            if (num_of_friends == 0) {
                System.out.println("Enter your first friend's id:");
            } else {
                System.out.println("Choose another friend to add (0 to stop):");
            }
            input = sc.nextLine();
            
            if ("0".equals(input)) {
                if (num_of_friends == 0) {
                    System.out.println("You must add at at least one friend.");
                    continue;
                } else {
                    System.out.println("Finished list of friends.");
                    break;
                }
            }
            if (!validate_input(input)) {
                System.out.println("Invalid input, enter a valid integer.");
                continue;
            }
            
            int friend_id = Integer.parseInt(input);
            
            if (friend_id > network.getNextUserId() - 1 || friend_id<0) {
                System.out.println("That user does not exist,try again.");
                continue;
            }
            
            friends_list.add(friend_id);
            num_of_friends++;
            
            if (num_of_friends >= 15) {
                System.out.println("You cant add any more friends.");
                break;
            }
        }
        int[] friend_list = new int[friends_list.size()];
        int count = 0;
        for (int id : friends_list) {
            friend_list[count] = id;
            count++;
        }

        int user1 = network.addUser(name,friend_list);
        
        String added_users_to_print = "";
        for (int id : friends_list) {
            added_users_to_print = added_users_to_print + (network.getUsers().get(id).name) + ", ";
        }
        System.out.println("Considering you have added users: " + added_users_to_print + "\nIn the form of id = number of times they appeared; " + "\nThe reccommended people to add for you are: " );
        System.out.println(network.recommendFriends(user1));
        System.out.println("The number of connected components in this network is:");
        System.out.println(network.countConnectedComponents());
        System.out.println("\n The Adjacency List of the social media network is:");
        for (Map.Entry<Integer, User> entry : network.users.entrySet()) {
            System.out.println(entry.getValue());
        } //Prints out all Users and their respective attributes


    }

    public static boolean validate_input(String input){
        try { 
            Integer.valueOf(input);
            return true;            
        } catch (Exception NumberFormaException) {
            return false;
        }
    }

}


