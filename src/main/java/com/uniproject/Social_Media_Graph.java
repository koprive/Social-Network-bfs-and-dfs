package com.uniproject;
import java.util.Map;


public class Social_Media_Graph {
    public static void main(String[] args) {

        Social_Media_Network network = new Social_Media_Network();

        for (Map.Entry<Integer, User> entry : network.UserList.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        } //Prints out all Users and their respective attributes

        int[] added_friends = {34,51,62,53,78,1};
        int user1 = network.add_user("placeholder",added_friends);
        System.out.println(network.recommend(user1));

        System.out.println(network.connected_components());
    }
}


