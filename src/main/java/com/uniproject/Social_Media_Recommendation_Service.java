package com.uniproject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

final class Social_Media_Recommendation_Service {
    private Social_Media_Recommendation_Service() {
    }

    static List<Entry<Integer, Integer>> findRecommendedFriends(Social_Media_Network network, int givenId) {
        Map<Integer, Integer> countReappearances = new HashMap<>();

        for (int friendId : network.getUsers().get(givenId).friendsList) {
            ArrayList<Integer> friendsOfFriend = network.getUsers().get(friendId).friendsList;

            for (int fofId : friendsOfFriend) {
                if (fofId == givenId || network.getUsers().get(givenId).friendsList.contains(fofId)) {
                    continue;
                }
                countReappearances.put(fofId, countReappearances.getOrDefault(fofId, 0) + 1);
            }

            for (int fofId : friendsOfFriend) {
                ArrayList<Integer> fofofIds = network.getUsers().get(fofId).friendsList;
                for (int fofofId : fofofIds) {
                    if (fofofId == givenId || network.getUsers().get(givenId).friendsList.contains(fofofId)) {
                        continue;
                    }
                    countReappearances.put(fofofId, countReappearances.getOrDefault(fofofId, 0) + 1);
                }
            }
        }

        return countReappearances.entrySet().stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
            .filter(entry -> entry.getValue() > 1)
            .toList();
    }
}