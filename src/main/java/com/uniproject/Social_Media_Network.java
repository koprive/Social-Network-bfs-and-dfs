package com.uniproject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public final class Social_Media_Network{
    public ArrayList<Integer> availableUserIds;
    private int nextUserId;
    public Map<Integer,User> users;
        /**
     * A constructor which initializes the free_ussers Arraylist, the user-id, and the Map of all users. 
     * It also runs the three methods to generate an already interconnected social media graph, and to find
     * how many islands are within it
     */
    public Social_Media_Network(){
        this.availableUserIds = new ArrayList<>();
        this.nextUserId = 1;
        this.users = new HashMap<>();
    }

    public void initializeDefaultNetwork(){
        Social_Media_Network_Manager.createRandomUsers(this, 100);
        Social_Media_Network_Manager.refreshAvailableUsers(this);
        Social_Media_Network_Manager.connectGeneratedUsers(this);
    }

        /**
         * this method is made so that the person executing the app can "connect" to the network
         * @param name Not necessarily unique user identifier
         * @param added_friends people the user wishes to add
         * @return The id of the user that was just created
         */
    public int addUser(String name, int[] addedFriends){
        return Social_Media_Network_Manager.addNewUser(this, name, addedFriends);
    }
    public int addUser(String name, ArrayList<Integer> addedFriends){
        return Social_Media_Network_Manager.addNewUser(this, name, addedFriends);
    }

    /**
     * Forces a connection between two users and increases their friend limits.
     * @param id The id of the first user.
     * @param id2 The id of the second user.
     */
    public void forceConnect(int id, int id2){
        Social_Media_Network_Manager.forceConnect(this, id, id2);
    }



    /**
     * Connects two users without changing their friend limits.
     * @param id The id of the first user.
     * @param id2 The id of the second user.
     */
    public void connect(int id, int id2){
        Social_Media_Network_Manager.connect(this, id, id2);
    }
    /**
     * Checks whether it is possible for the two users to add each other,whether one of them reached their friend limit
     * or if they are already added. This method is made for the connect_network() method to create an existing connected
     * network the user can go to.
     * @param id The id of the first user.
     * @param id2 The id of the second user.
     * @return "Failed" if they are already friends or if either one reached their friends limit, "Success otherwise".
     */
    public String canConnect(int id, int id2){
        return Social_Media_Network_Manager.canConnect(this, id, id2);
    }

    /**
     * Finds all users that have not filled their friends list already.
     */
    public void refreshAvailableUsers(){
        Social_Media_Network_Manager.refreshAvailableUsers(this);
    }


    /**
     * Recommends users that are not already in the original user's friend list, but that user might want to be friends with
     * them due to the amount of same people theyre friends with. It does 3rd level breadth first serach.
     * @param given_id The id of the user to whom we are recommending friends
     * @return A List of Map entries with the key value pair of (Integer:Integer)
     */
    public List<Entry<Integer, Integer>> recommendFriends(int givenId){
        return Social_Media_Recommendation_Service.findRecommendedFriends(this, givenId);

    }
    /**
     * This is the depth first search function, utilizing recursion.
     * @param current_id The id of the current user we are looking at.
     * @param visited The Set of all users that have already been visited.
     */
    public void depthFirstSearch(int currentId, Set<Integer> visited){
        Social_Media_Graph_Analysis_Service.depthFirstSearch(this, currentId, visited);
    }
    /**
     * Finds out how many islands of users there are.
     * @return An integer of exactly how many islands there are.
     */
    public int countConnectedComponents(){
        return Social_Media_Graph_Analysis_Service.countConnectedComponents(this);
    }

    Map<Integer, User> getUsers(){
        return this.users;
    }

    ArrayList<Integer> getAvailableUserIds(){
        return this.availableUserIds;
    }

    int getNextUserId(){
        return this.nextUserId;
    }

    void advanceNextUserId(){
        this.nextUserId ++;
    }
}