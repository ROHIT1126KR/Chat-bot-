package com.chat_app_backkend.Controller;

import com.chat_app_backkend.entities.Massage;
import com.chat_app_backkend.entities.Room;
import com.chat_app_backkend.payload.MassageRequest;
import com.chat_app_backkend.repositories.RoomRepository;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;

@Controller
@CrossOrigin("http://localhost:3000")
public class ChatController {

    private RoomRepository roomRepository;

    public ChatController(RoomRepository roomRepository){
        this.roomRepository=roomRepository;
    }

    // for sending and recieving massages

    @MessageMapping("/sendMassage/{roomId}")
    @SendTo("/topic/room/{roomId}")
    public Massage sendMassage(
            @DestinationVariable String roomId,
            @RequestBody MassageRequest request
            )throws Exception{

        Room room=roomRepository.findByRoomId(request.getRoomId());
   Massage massage = new Massage();
   massage.setContent(request.getContent());
   massage.setSender(request.getSender());
   massage.setTimestamp(LocalDateTime.now());

   if (room != null){
       room.getMassage().add(massage);
       roomRepository.save(room);
   }else {
       throw new RuntimeException("room not found!");
   }
   return  massage;
    }
}
