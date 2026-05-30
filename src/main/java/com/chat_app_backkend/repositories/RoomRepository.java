package com.chat_app_backkend.repositories;

import com.chat_app_backkend.entities.Room;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RoomRepository extends MongoRepository<Room,String> {

    //get room using room id
   Room findByRoomId(String roomId);

}
