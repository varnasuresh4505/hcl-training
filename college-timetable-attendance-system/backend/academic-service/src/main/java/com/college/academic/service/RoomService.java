package com.college.academic.service;

import com.college.academic.entity.Room;
import com.college.academic.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public Room createRoom(Room room) {

        validateRoom(room);

        String roomNumber = room.getRoomNumber()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (roomRepository.existsByRoomNumberIgnoreCase(roomNumber)) {
            throw new IllegalArgumentException("Room number already exists");
        }

        room.setRoomNumber(roomNumber);
        room.setRoomType(room.getRoomType().trim().toUpperCase(Locale.ROOT));
        room.setBuildingName(room.getBuildingName().trim());

        return roomRepository.save(room);
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Room getRoomById(Long roomId) {
        return roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));
    }

    public Room updateRoom(Long roomId, Room updatedRoom) {

        Room existingRoom = getRoomById(roomId);

        validateRoom(updatedRoom);

        String roomNumber = updatedRoom.getRoomNumber()
                .trim()
                .toUpperCase(Locale.ROOT);

        if (roomRepository
                .existsByRoomNumberIgnoreCaseAndRoomIdNot(
                        roomNumber, roomId)) {
            throw new IllegalArgumentException("Room number already exists");
        }

        existingRoom.setRoomNumber(roomNumber);
        existingRoom.setRoomType(
                updatedRoom.getRoomType().trim().toUpperCase(Locale.ROOT));
        existingRoom.setBuildingName(updatedRoom.getBuildingName().trim());
        existingRoom.setCapacity(updatedRoom.getCapacity());
        existingRoom.setIsActive(updatedRoom.getIsActive());

        return roomRepository.save(existingRoom);
    }

    public void deleteRoom(Long roomId) {
        Room room = getRoomById(roomId);
        roomRepository.delete(room);
    }

    private void validateRoom(Room room) {

        if (room.getRoomNumber() == null
                || room.getRoomNumber().isBlank()) {
            throw new IllegalArgumentException("Room number is required");
        }

        if (room.getRoomType() == null
                || !(room.getRoomType().equalsIgnoreCase("CLASSROOM")
                || room.getRoomType().equalsIgnoreCase("LABORATORY"))) {
            throw new IllegalArgumentException(
                    "Room type must be CLASSROOM or LABORATORY");
        }

        if (room.getBuildingName() == null
                || room.getBuildingName().isBlank()) {
            throw new IllegalArgumentException("Building name is required");
        }

        if (room.getCapacity() == null || room.getCapacity() <= 0) {
            throw new IllegalArgumentException(
                    "Room capacity must be greater than zero");
        }
    }
}

