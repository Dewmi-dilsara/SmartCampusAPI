package com.smartcampus.resource;

import com.smartcampus.model.Sensor;
import com.smartcampus.model.Room;

import com.smartcampus.exception.SensorNotFoundException;
import com.smartcampus.exception.LinkedResourceNotFoundException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Path("/sensors")
public class SensorResource {

    // =========================================
    // IN-MEMORY STORAGE
    // =========================================

    private static List<Sensor> sensors =
            new ArrayList<>();


    // =========================================
    // HELPER METHOD
    // =========================================

    public static List<Sensor> getAllSensors() {

        return sensors;
    }


    // =========================================
    // GET ALL SENSORS (WITH FILTER SUPPORT)
    // =========================================

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Sensor> getSensors(
            @QueryParam("type") String type) {

        // No filter → return all
        if (type == null || type.isEmpty()) {

            return sensors;
        }

        // Filter by type
        List<Sensor> filtered =
                new ArrayList<>();

        for (Sensor sensor : sensors) {

            if (sensor.getType()
                    .equalsIgnoreCase(type)) {

                filtered.add(sensor);
            }
        }

        return filtered;
    }


    // =========================================
    // GET SENSOR BY ID
    // =========================================

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Sensor getSensor(
            @PathParam("id") int id) {

        for (Sensor sensor : sensors) {

            if (sensor.getId() == id) {

                return sensor;
            }
        }

        throw new SensorNotFoundException(
                "Sensor not found with id: " + id);
    }


    // =========================================
    // ADD SENSOR (WITH 422 VALIDATION)
    // =========================================

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public String addSensor(Sensor sensor) {

        // 🔴 Check duplicate ID

        for (Sensor existing : sensors) {

            if (existing.getId() == sensor.getId()) {

                return "Sensor ID already exists";
            }
        }

        // 🔴 Validate type

        if (sensor.getType() == null ||
                sensor.getType().trim().isEmpty()) {

            return "Sensor type cannot be empty";
        }

        // 🔴 Validate room exists

        boolean roomExists = false;

        for (Room room :
                RoomResource.getRoomsStatic()) {

            if (room.getId()
                    == sensor.getRoomId()) {

                roomExists = true;
                break;
            }
        }

        // ⭐ THROW 422 ERROR

        if (!roomExists) {

            throw new LinkedResourceNotFoundException(
                    "Room ID does not exist"
            );
        }

        // ⭐ OPTIONAL DEFAULT STATUS

        if (sensor.getStatus() == null) {

            sensor.setStatus("ACTIVE");
        }

        sensors.add(sensor);

        return "Sensor added successfully";
    }


    // =========================================
    // UPDATE SENSOR
    // =========================================

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public String updateSensor(
            @PathParam("id") int id,
            Sensor updatedSensor) {

        for (Sensor sensor : sensors) {

            if (sensor.getId() == id) {

                // Validate type

                if (updatedSensor.getType() == null ||
                        updatedSensor.getType().trim().isEmpty()) {

                    return "Sensor type cannot be empty";
                }

                // Validate room exists

                boolean roomExists = false;

                for (Room room :
                        RoomResource.getRoomsStatic()) {

                    if (room.getId()
                            == updatedSensor.getRoomId()) {

                        roomExists = true;
                        break;
                    }
                }

                if (!roomExists) {

                    throw new LinkedResourceNotFoundException(
                            "Room ID does not exist"
                    );
                }

                // Update fields

                sensor.setType(
                        updatedSensor.getType());

                sensor.setLocation(
                        updatedSensor.getLocation());

                sensor.setRoomId(
                        updatedSensor.getRoomId());

                sensor.setStatus(
                        updatedSensor.getStatus());

                return "Sensor updated";
            }
        }

        throw new SensorNotFoundException(
                "Sensor not found with id: " + id);
    }


    // =========================================
    // DELETE SENSOR
    // =========================================

    @DELETE
    @Path("/{id}")
    public String deleteSensor(
            @PathParam("id") int id) {

        Iterator<Sensor> iterator =
                sensors.iterator();

        while (iterator.hasNext()) {

            Sensor sensor =
                    iterator.next();

            if (sensor.getId() == id) {

                iterator.remove();

                return "Sensor deleted";
            }
        }

        throw new SensorNotFoundException(
                "Sensor not found with id: " + id);
    }


    // =========================================
    // SUB-RESOURCE LOCATOR
    // =========================================

    @Path("/{id}/readings")
    public SensorReadingResource
    getReadingResource(
            @PathParam("id") int id) {

        boolean sensorExists = false;

        for (Sensor sensor : sensors) {

            if (sensor.getId() == id) {

                sensorExists = true;
                break;
            }
        }

        if (!sensorExists) {

            throw new SensorNotFoundException(
                    "Sensor not found with id: " + id);
        }

        return new SensorReadingResource(id);
    }

}