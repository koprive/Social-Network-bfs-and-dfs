package com.uniproject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import net.datafaker.Faker;

final class Social_Media_Network_Manager {
    private Social_Media_Network_Manager() {
    }

    static int addNewUser(Social_Media_Network network, String name, int[] addedFriends) {
        int numOfFriends = addedFriends.length;
        User user = new User(network.getNextUserId(), name, numOfFriends);
        network.getUsers().put(network.getNextUserId(), user);
        for (int personId : addedFriends) {
            if (personId < network.getNextUserId()) {
                forceConnect(network, network.getNextUserId(), personId);
            }
            else {
                System.out.println("Person with id " + personId + " does not exist.");
            }
        }
        network.advanceNextUserId();
        return network.getNextUserId() - 1;
    }
        static int addNewUser(Social_Media_Network network, String name, ArrayList<Integer> addedFriends) {
        int numOfFriends = addedFriends.size();
        User user = new User(network.getNextUserId(), name, numOfFriends);
        network.getUsers().put(network.getNextUserId(), user);
        for (int personId : addedFriends) {
            if (personId < network.getNextUserId()) {
                forceConnect(network, network.getNextUserId(), personId);
            }
            else {
                System.out.println("Person with id " + personId + " does not exist.");
            }
        }
        network.advanceNextUserId();
        return network.getNextUserId() - 1;
    }

    static void forceConnect(Social_Media_Network network, int id, int id2) {
        network.getUsers().get(id).addFriend(id2);
        network.getUsers().get(id2).addFriend(id);
        network.getUsers().get(id).maxFriends ++;
        network.getUsers().get(id2).maxFriends ++;
    }

    static void connect(Social_Media_Network network, int id, int id2) {
        network.getUsers().get(id).addFriend(id2);
        network.getUsers().get(id2).addFriend(id);
    }

    static String canConnect(Social_Media_Network network, int id, int id2) {
        if (network.getUsers().get(id).friendsList.size() >= network.getUsers().get(id).maxFriends) {
            return "Failed";
        }
        if (network.getUsers().get(id2).friendsList.size() >= network.getUsers().get(id2).maxFriends) {
            return "Failed";
        }
        if (network.getUsers().get(id2).friendsList.contains(id)) {
            return "Failed";
        }
        return "Success";
    }

    static void createRandomUsers(Social_Media_Network network, int numberOfPeople) {
        Random randomizer = new Random();
        Locale albanianLocale = new Locale.Builder().setLanguage("sq").setRegion("AL").build();
        Faker faker = new Faker(albanianLocale);
        for (int index = 0; index < numberOfPeople; index++) {
            int numOfFriends = randomizer.nextInt(1, (numberOfPeople / 10) + 1);
            String firstName = faker.name().firstName();
            String lastName = faker.name().lastName();
            User newUser = new User(network.getNextUserId(), firstName + " " + lastName, numOfFriends);
            network.getUsers().put(network.getNextUserId(), newUser);
            network.advanceNextUserId();
        }
    }

    static void connectGeneratedUsers(Social_Media_Network network) {
        for (int userId = 1; userId < network.getNextUserId(); userId++) {
            if (network.getAvailableUserIds().contains(userId)) {
                network.getAvailableUserIds().remove(Integer.valueOf(userId));
            }
            if (network.getUsers().get(userId).maxFriends > network.getAvailableUserIds().size()) {
                network.getUsers().get(userId).maxFriends = network.getAvailableUserIds().size();
            }

            Collections.shuffle(network.getAvailableUserIds());
            int userFriendable = network.getUsers().get(userId).maxFriends;
            List<Integer> availableFriends = new ArrayList<>(network.getAvailableUserIds().subList(0, userFriendable));

            for (int friendId : availableFriends) {
                if (canConnect(network, userId, friendId).equals("Success")) {
                    connect(network, userId, friendId);
                }
            }

            network.getUsers().get(userId).maxFriends = network.getUsers().get(userId).friendsList.size();
            refreshAvailableUsers(network);
        }
    }

    static void refreshAvailableUsers(Social_Media_Network network) {
        network.getAvailableUserIds().clear();
        for (int userId = 1; userId < network.getNextUserId(); userId++) {
            if (network.getUsers().get(userId).maxFriends > network.getUsers().get(userId).friendsList.size()) {
                network.getAvailableUserIds().add(userId);
            }
        }
    }
}