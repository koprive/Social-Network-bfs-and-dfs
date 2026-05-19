package com.uniproject;
import java.util.ArrayList;
public class User{
    public String name;
    private final int userId;
    public int maxFriends;
    public ArrayList<Integer> friendsList;
    private ArrayList<String> friendslist_to_print;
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
        this.friendslist_to_print = new ArrayList<>();
        for (int id : this.friendsList) {
            this.friendslist_to_print.add(center(Integer.valueOf(id).toString(),3));
        }
        return (center(Integer.valueOf(this.userId).toString(),3) + " | " + center(name,30) + " , " + friendslist_to_print);
    }

    public static String center(String text, int width) {
    if (text == null) text = "";
    if (text.length() >= width) 
        return text;
    
    int needed_spaces = width - text.length();
    // the needed padding left and right
    int left_spaces = needed_spaces / 2;
    // left padding 
    int right_spaces = needed_spaces - left_spaces;
    //right padding is whatevers left on the other side
    return " ".repeat(left_spaces) + text + " ".repeat(right_spaces);
}
}
