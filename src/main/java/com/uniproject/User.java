package com.uniproject;
import java.util.ArrayList;
public class User{
    public String name;
    private final int userId;
    public int maxFriends;
    public ArrayList<Integer> friendsList;
    /**
     * Constructor
     * @param id A unique number to identify the user.
     * @param name The non-unique name by which the user can be accessed.
     * @param maxFriends The limit of how many people this person can have added as friends.
     */
    public User(int id,String name,int maxFriends) {
        this.userId = id;
        this.name = name;
        this.maxFriends = maxFriends;
        this.friendsList = new ArrayList<>();
    }

    /**
        * Adds another user to this user's friends list.
     * @param friend_id This parameter doesn't have to be a real id.
     */
    public void addFriend(int friendId) {
        this.friendsList.add(friendId);
    }
    /**
     * Handles how print(user object) behaves and overrides the superclass method. It prints out just
     * the user name and who they are friends with, a matrix in a way
     */
    @Override
    public String toString(){ 
        return (userId + " : " + name + " , " + friendsList); 
    }
}
