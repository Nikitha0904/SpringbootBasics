package com.example.friend.repository;

import com.example.friend.model.Friend;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class FriendsRepository {
    private List<Friend> friends = new ArrayList<>(List.of(
            new Friend("John", "New York", 25),
            new Friend("Jane", "Los Angeles", 30),
            new Friend("Bob", "Chicago", 35),
            new Friend("Alice", "Houston", 28),
            new Friend("Mike", "Phoenix", 32)
    ));

    public List<Friend> getAllFriends() {
        return friends;
    }

    public Friend addFriend(Friend friend) {
        friends.add(friend);
        return friend;
    }

    public void deleteFriendByName(String name) {
        friends.removeIf(friend -> friend.getName().equals(name));
    }

    public Friend getFriendByName(String name) {
        return friends.stream()
                .filter(friend -> friend.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    public Friend updateFriend(String name, Friend updatedFriend) {
        for (Friend friend : friends) {
            if (friend.getName().equals(name)) {
                friend.setCity(updatedFriend.getCity());
                friend.setAge(updatedFriend.getAge());
                return friend;
            }
        }
        return null; // or throw an exception if friend not found
    }

    public Friend updateFriendData(String name, Friend updatedFriend) {
        for (Friend friend : friends) {
            if (friend.getName().equals(name)) {
                if (updatedFriend.getCity() != null) {
                    friend.setCity(updatedFriend.getCity());
                }
                if (updatedFriend.getAge() != null) {
                    friend.setAge(updatedFriend.getAge());
                }
                return friend;
            }
        }
        return null;
    }



}
