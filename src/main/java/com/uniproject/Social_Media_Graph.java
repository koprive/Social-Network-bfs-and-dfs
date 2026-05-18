package com.uniproject;
import java.util.Map;


public class Social_Media_Graph {
    public static void main(String[] args) {

        Social_Media_Network network = new Social_Media_Network();
        network.initializeDefaultNetwork();

        for (Map.Entry<Integer, User> entry : network.users.entrySet()) {
            System.out.println(entry.getValue());
        } //Prints out all Users and their respective attributes

        int[] added_friends = {34,51,62,53,78,1};
        int user1 = network.addUser("placeholder",added_friends);
        System.out.println(network.recommendFriends(user1));

        System.out.println(network.countConnectedComponents());
    }
}


