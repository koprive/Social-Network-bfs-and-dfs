package com.uniproject;
import java.util.ArrayList;
class User{
    public String name;
    private int id;
    public int num_of_friends;
    public ArrayList<Integer> friends_list;
    /**
     * Constructor
     * @param id A unique number to identify the user.
     * @param name The non-unique name by which the user can be accessed.
     * @param num_of_friends The limit of how many people this person can have added as friends.
     */
    public User(int id,String name,int num_of_friends) {
        this.id = id;
        this.name = name;
        this.num_of_friends = num_of_friends;
        this.friends_list = new ArrayList<>();
    }

    /**
     * Alters this user's friends_list and adds someone else to it.
     * @param friend_id This parameter doesn't have to be a real id.
     */
    public void add_friend(int friend_id) {
        this.friends_list.add(friend_id);
    }
    /**
     * Handles how print(user object) behaves and overrides the superclass method. It prints out just
     * the user name and who they are friends with, a matrix in a way
     */
    @Override
    public String toString(){ 
        return (name + " , " + friends_list); 
    }
}
