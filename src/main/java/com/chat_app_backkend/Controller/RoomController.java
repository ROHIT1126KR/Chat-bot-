package com.chat_app_backkend.Controller;

import com.chat_app_backkend.entities.Massage;
import com.chat_app_backkend.entities.Room;
import com.chat_app_backkend.repositories.RoomRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")
@RequestMapping("api/v1/rooms")
public class RoomController {

    private  RoomRepository roomRepository;

    public RoomController(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    // Create room
    @PostMapping
    public ResponseEntity<?> createRoom(@RequestBody String roomId) {
        Room existingRoom = roomRepository.findByRoomId(roomId);

        if (existingRoom != null) {
            return ResponseEntity.badRequest().body("Room already exists");
        }

        Room room = new Room();
        room.setRoomId(roomId);

        Room savedRoom = roomRepository.save(room);
        return ResponseEntity.status(HttpStatus.CREATED).body(room);
    }

    //get room
    @GetMapping("/{roomId}")
    public ResponseEntity<?> joinRoom(
            @PathVariable String roomId
            ){
       Room room= roomRepository.findByRoomId(roomId);
     if (room == null){
         return ResponseEntity.badRequest().body("Room not found!");


     }

     return ResponseEntity.ok(room);
    }

    //get massages of room
    @GetMapping("/{roomId}/massages")
    public ResponseEntity<List<Massage>> getMassages(
            @PathVariable String roomId,
            @RequestParam(value="page", defaultValue = "0",required = false) int page,
            @RequestParam(value = "size",defaultValue = "20",required = false) int size
    ){
        Room room = roomRepository.findByRoomId(roomId);
        if (room == null){
          return ResponseEntity.badRequest().build();
        }
        //get massages
        //pagination
        List<Massage> massages = room.getMassage();

        int start = Math.max(0,massages.size()-(page+1)*size);
        int end = Math.min(massages.size(),start+size);
        List<Massage> paginatedMassage = massages.subList(start,end);
        return ResponseEntity.ok(massages);

    }
}
