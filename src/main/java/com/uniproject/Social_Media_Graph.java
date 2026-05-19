package com.uniproject;
import java.util.Map;
import java.util.Scanner;


public class Social_Media_Graph {
    public static void main(String[] args) {

        Social_Media_Network network = new Social_Media_Network();
        Scanner sc = new Scanner(System.in);
        network.initializeDefaultNetwork();
        int[] added_friends = {34,51,62,53,78,1};
        System.out.println("Choose your username: ");
        String input = sc.nextLine();
        int user1 = network.addUser(input,added_friends);
        String added_users_to_print = "";
        for (int id : added_friends) {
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

}


