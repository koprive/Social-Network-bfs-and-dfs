package com.uniproject;
import net.datafaker.Faker;
import java.util.Locale;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;
import java.util.Set;

public final class Social_Media_Network{
    public ArrayList<Integer> free_users;
    private int id;
    public Map<Integer,User> UserList;
        /**
     * A constructor which initializes the free_ussers Arraylist, the user-id, and the Map of all users. 
     * It also runs the three methods to generate an already interconnected social media graph, and to find
     * how many islands are within it
     */
    public Social_Media_Network(){
        this.free_users = new ArrayList<>();
        this.id = 1;
        this.UserList = new HashMap<>();

        this.populate_network(100);
        this.find_free_users();
        this.connect_network();


    }

        /**
         * this method is made so that the person executing the app can "connect" to the network
         * @param name Not necessarily unique user identifier
         * @param added_friends people the user wishes to add
         * @return The id of the user that was just created
         */
    public int add_user(String name, int[] added_friends){
        int num_of_friends = added_friends.length;
        User user = new User(this.id, name, num_of_friends);
        this.UserList.put(this.id,user); //Adds new user to userlist
        for (int person_id:added_friends) {
            if (person_id < this.id) {
                this.mcadd(this.id,person_id); //Force adds all people
            }
            else {
                System.out.println("Person with id " + person_id + " does not exist.");
            }
        }
        this.id++;
        return this.id-1;
    }
    /**
     * Mcadd just forcefully connects two people ignoring whether theyve reached the friend limit or not.
     * Usually used by the person running the code, increaes num_of_friends.
     * @param id The id of the first user.
     * @param id2 The id of the second user.
     */
    public void mcadd(int id,int id2){
        this.UserList.get(id).add_friend(id2);
        this.UserList.get(id2).add_friend(id);
        this.UserList.get(id).num_of_friends ++;
        this.UserList.get(id2).num_of_friends ++;
        //force adds anyone.
    }



    /**
     * Connects two people, similar to mcadd but doesnt increase num_of_friends
     * @param id The id of the first user.
     * @param id2 The id of the second user.
     */
    public void connect(int id, int id2){
        this.UserList.get(id).add_friend(id2);
        this.UserList.get(id2).add_friend(id);
    }
    /**
     * Checks whether it is possible for the two users to add each other,whether one of them reached their friend limit
     * or if they are already added. This method is made for the connect_network() method to create an existing connected
     * network the user can go to.
     * @param id The id of the first user.
     * @param id2 The id of the second user.
     * @return "Failed" if they are already friends or if either one reached their friends limit, "Success otherwise".
     */
    public String connect_check(int id, int id2){
        if (this.UserList.get(id).friends_list.size() >=this.UserList.get(id).num_of_friends) {
            return "Failed";
        }
        if (this.UserList.get(id2).friends_list.size() >=this.UserList.get(id2).num_of_friends) {
            return "Failed";
        }
        if (this.UserList.get(id2).friends_list.contains(id)) {
            return "Failed";
        }
        return "Success";
    }

    /**
     * This method just creates a specific number of user objects and adds them to the UserList, which keeps track of all
     * existing users
     * @param number_of_people How many people we want the network to have.
     */
    final void populate_network(int number_of_people) {
        Random randomizer = new Random();
        Locale albanianLocale = new Locale("sq", "AL");
        Faker faker = new Faker(albanianLocale);
        for (int i=0;i<number_of_people;i++){
            int num_of_friends = randomizer.nextInt(1,(number_of_people/10)+1);
            String first_name = faker.name().firstName();
            String last_name = faker.name().lastName();
            User new_user = new User(this.id, first_name+ " " + last_name,num_of_friends);
            this.UserList.put(this.id, new_user);
            this.id ++;
        }
    }

    /**
     * This method takes the already existing users, and creates random friendships between them with no weights.
     */
    final void connect_network(){
        for(int userid = 1; userid<this.id;userid++){
            if (this.free_users.contains(userid)){
                this.free_users.remove(Integer.valueOf(userid)); //removes your own id from available users list
            }
            if (this.UserList.get(userid).num_of_friends > this.free_users.size()){
                this.UserList.get(userid).num_of_friends = this.free_users.size();
            } //if this users number of friends is bigger than all the available users, it lowers it so it fits perfectly
            
            Collections.shuffle(free_users);
            int user_friendable = this.UserList.get(userid).num_of_friends;
            List<Integer> available_friends = new ArrayList<>(this.free_users.subList(0, user_friendable));
            //Just an overcomplicated way to take a random n users from the available free users


            for (int friend_id:available_friends) {
                if (this.connect_check(userid,friend_id).equals("Success")) {
                    this.connect(userid,friend_id);
                }//for every available friend, if possible to add, add them
            }
            
            this.UserList.get(userid).num_of_friends = this.UserList.get(userid).friends_list.size();
            //last failsafe, if something went wrong then it'll lower the num of friends to the number of ppl they have added
            this.find_free_users();
            
        }
    }

    /**
     * Finds all users that have not filled their friends list already.
     */
    public void find_free_users(){
        this.free_users.clear();
        for(int userid = 1; userid<this.id;userid++){
            if (this.UserList.get(userid).num_of_friends > this.UserList.get(userid).friends_list.size()){
                this.free_users.add(userid);
            }//if any user object can add more friends, it adds them to the free_users list
        }
    }


    /**
     * Recommends users that are not already in the original user's friend list, but that user might want to be friends with
     * them due to the amount of same people theyre friends with. It does 3rd level breadth first serach.
     * @param given_id The id of the user to whom we are recommending friends
     * @return A List of Map entries with the key value pair of (Integer:Integer)
     */
    public List<Entry<Integer, Integer>> recommend(int given_id){

        Map<Integer,Integer> count_reappearances = new HashMap<>();
        List<Map.Entry<Integer, Integer>> to_recommend = new ArrayList<>();
        
        for (int friend:this.UserList.get(given_id).friends_list){ 
            ArrayList<Integer> friends_of_friend = this.UserList.get(friend).friends_list;

            for (int fof_id:friends_of_friend){ //recommend any friends of your friends if they appear multiple times
                if (fof_id == given_id || this.UserList.get(given_id).friends_list.contains(fof_id)){
                    continue;
                }
                if (!count_reappearances.containsKey(fof_id)){
                    count_reappearances.put(fof_id,1);
                }
                else {
                    count_reappearances.put(fof_id, count_reappearances.get(fof_id) + 1);
                }
            }
            for (int fof_id:friends_of_friend){//Goes on and checks for friends of friends of friends.
            ArrayList<Integer> fofof_ids = this.UserList.get(fof_id).friends_list;
                for (int fofof_id:fofof_ids){
                    if (fofof_id == given_id || this.UserList.get(given_id).friends_list.contains(fofof_id)){
                    continue;
                }
                if (!count_reappearances.containsKey(fofof_id)){
                    count_reappearances.put(fofof_id,1);
                }
                else {
                    int a = count_reappearances.get(fofof_id);
                    a ++;
                    count_reappearances.put(fofof_id,a);
                }
                }
            }
        }
// end of for loops
        to_recommend = count_reappearances.entrySet().stream().sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed()).filter(entry -> entry.getValue()>1).toList();
        //Sorts the recommendations based on how many times people reappeared, highest to lowest
        //And filters out any recommendations that appeared just once.
        return to_recommend;

    }
    /**
     * This is the depth first search function, utilizing recursion.
     * @param current_id The id of the current user we are looking at.
     * @param visited The Set of all users that have already been visited.
     */
    public void dfs_function(int current_id, Set<Integer> visited){
        visited.add(current_id);
        for (int neighbour:this.UserList.get(current_id).friends_list){
            if (!visited.contains(neighbour)){ //if the neighbour is not in visited, call this function again on them.
                this.dfs_function(neighbour, visited);
            }
        }
    }
    /**
     * Finds out how many islands of users there are.
     * @return An integer of exactly how many islands there are.
     */
    public int connected_components(){
        Set<Integer> visited = new HashSet<>();
        ArrayList<ArrayList<Integer>> groups = new ArrayList<>();
        for (int userid:this.UserList.keySet()){
            if (!visited.contains(userid)){
                Set<Integer> group_members = new HashSet<>();
                this.dfs_function(userid, group_members);
                //The recursion will loop until its visited the entirety of one "island", once thats done itll add all members to
                //visited and go on to find other islands if they exist.
                groups.add(new ArrayList<>(group_members));
                visited.addAll(group_members);
            }
        }
        return groups.size();//returns the number of islands
    }
}