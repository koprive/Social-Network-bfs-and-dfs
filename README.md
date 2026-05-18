# Social-Network-bfs-and-dfs

This project simulates a social media network.

It creates random users, connects them like a graph, suggests new friends, and counts how many separate groups exist in the network.

## What This Project Does

When the program runs, it:

1. Creates a list of fake users.
2. Gives each user a limit for how many friends they can have.
3. Connects the users together.
4. Suggests possible friends based on shared connections.
5. Counts how many disconnected groups exist.

## Classes In The Project

The project is now split into smaller classes so each class has one clear job.

### `pom.xml`
The Maven build file.

It tells Maven:

* The project name and version.
* Java 17 as the source and target level.
* The `datafaker` dependency, which generates random names for users.
* JUnit for tests.
* Which plugins to use for building and testing.

### `README.md`
The document you are reading now.

It explains the project structure in simple words.

### `src/main/java/com/uniproject/Social_Media_Graph.java`
The main program.

This class starts the app and shows the output.

* Creates a `Social_Media_Network`.
* Calls `initializeDefaultNetwork()` to generate and connect the sample graph.
* Prints every user.
* Adds one extra test user.
* Shows friend recommendations for that user.
* Prints how many connected groups the network has.

### `src/main/java/com/uniproject/Social_Media_Network.java`
The central network class.

This class stores the network data and gives other parts of the program access to it.

It keeps:

* All users in a map.
* A list of users who can still accept friends.
* The next user id.

It also passes work to helper classes instead of doing everything itself.

Important methods in this class:

* `Social_Media_Network()` creates an empty network.
* `initializeDefaultNetwork()` builds the first 100 generated users and connects them.
* `addUser(String name, int[] addedFriends)` adds a new user chosen by the program.
* `forceConnect(int id, int id2)` forces a friendship even if limits are ignored.
* `connect(int id, int id2)` connects two users normally.
* `canConnect(int id, int id2)` checks if two users can still become friends.
* `refreshAvailableUsers()` refreshes the list of users that can still accept more friends.
* `recommendFriends(int givenId)` asks the recommendation service for suggestions.
* `depthFirstSearch(int currentId, Set<Integer> visited)` asks the graph service to do DFS.
* `countConnectedComponents()` asks the graph service how many groups exist.

### `src/main/java/com/uniproject/Social_Media_Network_Manager.java`
The class that builds and updates the network.

This class does the setup work:

* `createRandomUsers()` creates fake users with random names.
* `connectGeneratedUsers()` connects users together at the start.
* `refreshAvailableUsers()` finds which users still have room for more friends.
* `addNewUser()` adds a new user with chosen friends.
* `forceConnect()` adds a friendship even if limits are ignored.
* `canConnect()` checks whether two users can be linked.

### `src/main/java/com/uniproject/Social_Media_Recommendation_Service.java`
The class that suggests friends.

This class looks at the network around one user and finds people they may know.

`findRecommendedFriends()` checks friends-of-friends and friends-of-friends-of-friends, counts how often each person appears, and returns the most likely suggestions first.

### `src/main/java/com/uniproject/Social_Media_Graph_Analysis_Service.java`
The class that analyzes the graph.

`depthFirstSearch()` uses recursion to walk through connected users.

`countConnectedComponents()` finds every connected group in the network and counts how many separate groups there are.

### `src/main/java/com/uniproject/User.java`
The user class.

This class represents one person in the network.

It stores:

* The user's name.
* The user ID.
* The maximum number of friends allowed.
* The current list of friends.

It also provides:

* `add_friend(int friend_id)` to add a connection.
* `toString()` to print the user in a readable format.

### `src/test/java/com/uniproject/AppTest.java`
The default Maven test file.

Right now it only contains a simple placeholder test.

### `target/`
The Maven output folder.

This folder is created when you build or test the project. It contains compiled files, so it is not part of the source code.

## How The Project Works

1. The network starts by generating a fixed number of users.
2. Each user gets a random friend limit and a randomly generated name.
3. The project then connects users into an undirected graph.
4. Friend recommendations are produced by counting repeated appearances among nearby nodes in the graph.
5. Connected components are found with recursive depth-first search.

## Simple Flow

If you follow the code from start to finish:

* `Social_Media_Graph` starts everything.
* `Social_Media_Network` stores the data.
* `Social_Media_Network_Manager` creates users and connections.
* `Social_Media_Recommendation_Service` suggests friends.
* `Social_Media_Graph_Analysis_Service` counts connected groups.
* `User` represents each person.

Main data names:

* `users` stores all people in the network.
* `availableUserIds` stores the users who can still accept more friends.

The graph idea is simple:

* Each user is a node.
* Each friendship is a connection between nodes.
* Groups of connected users are called connected components.

## Running The Project

Use Maven from the project root:

```bash
mvn test
```

To run the main class from an IDE, execute `com.uniproject.Social_Media_Graph`.

## Notes

* User IDs start at 1.
* The generated network is random, so output changes between runs.
* The recommendation logic filters out people who are already friends with the target user.
