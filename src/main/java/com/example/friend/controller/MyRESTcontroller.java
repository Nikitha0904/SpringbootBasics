package com.example.friend.controller;

import com.example.friend.model.Friend;
import com.example.friend.service.Friendservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MyRESTcontroller {
    @Autowired
    private Friendservice friendService;

    @GetMapping("/all")
    public List<Friend> getAllFriends() {
        return friendService.getAllFriends();
    }

    @PostMapping("/add")
    public Friend addFriend(@RequestBody Friend friend) {
        System.out.println("Adding friend: " + friend.getName() + ", " + friend.getCity() + ", " + friend.getAge());
        return friendService.addFriend(friend);
    }

    @DeleteMapping("/delete/{name}")
    public void deleteFriendByName(@PathVariable String name) {
        System.out.println("Deleting friend with name: " + name);
        friendService.deleteFriendByName(name);
    }

    @PutMapping("/update/{name}")
    public Friend updateFriend(@PathVariable String name, @RequestBody Friend updatedFriend) {
        System.out.println("Updating friend with name: " + name);
        return friendService.updateFriend(name, updatedFriend);
    }

    @PatchMapping("/updateData/{name}")
    public Friend updateFriendData(@PathVariable String name, @RequestBody Friend updatedFriend) {
        System.out.println("Updating friend data with name: " + name);
        return friendService.updateFriendData(name, updatedFriend);
    }

    @GetMapping("/getByName/{name}")
    public Friend getFriendByName(@PathVariable String name) {
        return friendService.getByName(name);
    }


}
