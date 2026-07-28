package com.example.friend.service;

import com.example.friend.model.Friend;
import com.example.friend.repository.FriendsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Friendservice {
    @Autowired
    private FriendsRepository friendsRepository;

    public List<Friend> getAllFriends() {
        return friendsRepository.getAllFriends();
    }
     public Friend addFriend(Friend friend) {
         return friendsRepository.addFriend(friend);
     }

     public void deleteFriendByName(String name) {
         friendsRepository.deleteFriendByName(name);
     }

     public Friend getByName(String name) {
            return friendsRepository.getFriendByName(name);
     }

     public Friend updateFriend(String name, Friend updatedFriend) {
            return friendsRepository.updateFriend(name, updatedFriend);
     }

     public Friend updateFriendData(String name, Friend updatedFriend) {
            return friendsRepository.updateFriendData(name, updatedFriend);
     }


}
