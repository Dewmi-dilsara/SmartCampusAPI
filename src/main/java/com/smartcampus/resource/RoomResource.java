package com.smartcampus.resource;

import com.smartcampus.model.Room;
import com.smartcampus.model.Sensor;

import com.smartcampus.exception.RoomNotFoundException;
import com.smartcampus.exception.RoomNotEmptyException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Path("/rooms")
public class RoomResource {

    // In-memory storage
    private static List<Room> rooms =
            new ArrayList<>();


    // =========================================
    // ⭐ HELPER METHOD (IMPORTANT FOR SENSORS)
    // =========================================

    public static List<Room> getRoomsStatic() {

        return rooms;
    }


    // ==============================
    // GET ALL ROOMS
    // ==============================

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Room> getRooms() {

        return rooms;
    }


    // ==============================
    // GET ROOM BY ID
    // ==============================

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Room getRoom(
            @PathParam("id") int id) {

        for (Room room : rooms) {

            if (room.getId() == id) {

                return room;
            }
        }

        throw new RoomNotFoundException(
                "Room not found with id: " + id);
    }


    // ==============================
    // ADD ROOM (WITH VALIDATION)
    // ==============================

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public String addRoom(Room room) {

        // Check duplicate ID

        for (Room existing : rooms) {

            if (existing.getId() == room.getId()) {

                return "Room ID already exists";
            }
        }

        // Validate capacity

        if (room.getCapacity() <= 0) {

            return "Room capacity must be greater than 0";
        }

        rooms.add(room);

        return "Room added successfully";
    }


    // ==============================
    // UPDATE ROOM (WITH VALIDATION)
    // ==============================

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public String updateRoom(
            @PathParam("id") int id,
            Room updatedRoom) {

        for (Room room : rooms) {

            if (room.getId() == id) {

                // Validate capacity

                if (updatedRoom.getCapacity() <= 0) {

                    return "Room capacity must be greater than 0";
                }

                room.setName(
                        updatedRoom.getName());

                room.setCapacity(
                        updatedRoom.getCapacity());

                return "Room updated";
            }
        }

        throw new RoomNotFoundException(
                "Room not found with id: " + id);
    }


    // ==============================
    // DELETE ROOM (FIXED — SAFE)
    // ==============================

    @DELETE
    @Path("/{id}")
    public String deleteRoom(
            @PathParam("id") int id) {

        // 🔴 Check if sensors exist

        for (Sensor sensor :
                SensorResource.getAllSensors()) {

            if (sensor.getRoomId() == id) {

                // Throw proper exception

                throw new RoomNotEmptyException(
                        "Room cannot be deleted because it has sensors."
                );
            }
        }

        // 🔴 Use Iterator to avoid ConcurrentModificationException

        Iterator<Room> iterator =
                rooms.iterator();

        while (iterator.hasNext()) {

            Room room = iterator.next();

            if (room.getId() == id) {

                iterator.remove();

                return "Room deleted";
            }
        }

        throw new RoomNotFoundException(
                "Room not found with id: " + id);
    }


    // ==============================
    // GET SENSORS IN A ROOM
    // ==============================

    @GET
    @Path("/{id}/sensors")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Sensor> getSensorsByRoom(
            @PathParam("id") int roomId) {

        List<Sensor> result =
                new ArrayList<>();

        boolean roomExists = false;

        // Check room exists

        for (Room room : rooms) {

            if (room.getId() == roomId) {

                roomExists = true;
                break;
            }
        }

        if (!roomExists) {

            throw new RoomNotFoundException(
                    "Room not found with id: " + roomId);
        }

        // Get sensors

        for (Sensor sensor :
                SensorResource.getAllSensors()) {

            if (sensor.getRoomId()
                    == roomId) {

                result.add(sensor);
            }
        }

        return result;
    }

}