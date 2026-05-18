package com.uniproject;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

final class Social_Media_Graph_Analysis_Service {
    private Social_Media_Graph_Analysis_Service() {
    }

    static void depthFirstSearch(Social_Media_Network network, int currentId, Set<Integer> visited) {
        visited.add(currentId);
        for (int neighbour : network.getUsers().get(currentId).friendsList) {
            if (!visited.contains(neighbour)) {
                depthFirstSearch(network, neighbour, visited);
            }
        }
    }

    static int countConnectedComponents(Social_Media_Network network) {
        Set<Integer> visited = new HashSet<>();
        List<ArrayList<Integer>> groups = new ArrayList<>();
        for (int userId : network.getUsers().keySet()) {
            if (!visited.contains(userId)) {
                Set<Integer> groupMembers = new HashSet<>();
                depthFirstSearch(network, userId, groupMembers);
                groups.add(new ArrayList<>(groupMembers));
                visited.addAll(groupMembers);
            }
        }
        return groups.size();
    }
}