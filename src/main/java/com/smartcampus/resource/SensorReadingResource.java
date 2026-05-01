package com.smartcampus.resource;

import com.smartcampus.model.SensorReading;
import com.smartcampus.model.Sensor;

import com.smartcampus.exception.ReadingNotFoundException;
import com.smartcampus.exception.SensorNotFoundException;
import com.smartcampus.exception.SensorUnavailableException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Path("/readings")
public class SensorReadingResource {

    private static List<SensorReading> readings =
            new ArrayList<>();

    private int sensorId;


    // =========================================
    // CONSTRUCTOR
    // =========================================

    public SensorReadingResource(int sensorId) {

        this.sensorId = sensorId;

        boolean sensorExists = false;

        for (Sensor sensor :
                SensorResource.getAllSensors()) {

            if (sensor.getId() == sensorId) {

                sensorExists = true;
                break;
            }
        }

        if (!sensorExists) {

            throw new SensorNotFoundException(
                    "Sensor not found with id: " + sensorId);
        }
    }


    // ==============================
    // GET ALL READINGS
    // ==============================

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<SensorReading> getReadings() {

        List<SensorReading> result =
                new ArrayList<>();

        for (SensorReading reading : readings) {

            if (reading.getSensorId() == sensorId) {

                result.add(reading);
            }
        }

        return result;
    }


    // ==============================
    // GET READING BY ID
    // ==============================

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public SensorReading getReading(
            @PathParam("id") int id) {

        for (SensorReading reading : readings) {

            if (reading.getId() == id &&
                reading.getSensorId() == sensorId) {

                return reading;
            }
        }

        throw new ReadingNotFoundException(
                "Reading not found with id: " + id);
    }


    // ==============================
    // ADD READING (UPDATED ⭐)
    // ==============================

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public String addReading(
            SensorReading reading) {

        // 🔴 Find sensor

        Sensor sensor = null;

        for (Sensor s :
                SensorResource.getAllSensors()) {

            if (s.getId() == sensorId) {

                sensor = s;
                break;
            }
        }

        // 🔴 Safety check

        if (sensor == null) {

            throw new SensorNotFoundException(
                    "Sensor not found with id: " + sensorId);
        }


        // ⭐ MAINTENANCE CHECK (IMPORTANT)

        if (sensor.getStatus() != null &&
                sensor.getStatus()
                        .equalsIgnoreCase("MAINTENANCE")) {

            throw new SensorUnavailableException(
                    "Sensor is under maintenance");
        }


        // 🔴 Duplicate reading ID

        for (SensorReading existing : readings) {

            if (existing.getId() == reading.getId()) {

                return "Reading ID already exists";
            }
        }


        // 🔴 Validate value

        if (reading.getValue() <= 0) {

            return "Reading value must be positive";
        }


        // 🔴 Validate timestamp

        if (reading.getTimestamp() == null ||
                reading.getTimestamp()
                        .trim().isEmpty()) {

            return "Timestamp cannot be empty";
        }


        // Assign sensor ID

        reading.setSensorId(sensorId);

        readings.add(reading);


        // ⭐ UPDATE SENSOR CURRENT VALUE (REQUIRED)

        sensor.setCurrentValue(
                reading.getValue());

        return "Reading added successfully";
    }


    // ==============================
    // UPDATE READING
    // ==============================

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public String updateReading(
            @PathParam("id") int id,
            SensorReading updatedReading) {

        for (SensorReading reading : readings) {

            if (reading.getId() == id &&
                reading.getSensorId() == sensorId) {

                if (updatedReading.getValue() <= 0) {

                    return "Reading value must be positive";
                }

                if (updatedReading.getTimestamp() == null ||
                        updatedReading.getTimestamp()
                                .trim().isEmpty()) {

                    return "Timestamp cannot be empty";
                }

                reading.setValue(
                        updatedReading.getValue());

                reading.setTimestamp(
                        updatedReading.getTimestamp());

                return "Reading updated";
            }
        }

        throw new ReadingNotFoundException(
                "Reading not found with id: " + id);
    }


    // ==============================
    // DELETE READING
    // ==============================

    @DELETE
    @Path("/{id}")
    public String deleteReading(
            @PathParam("id") int id) {

        Iterator<SensorReading> iterator =
                readings.iterator();

        while (iterator.hasNext()) {

            SensorReading reading =
                    iterator.next();

            if (reading.getId() == id &&
                reading.getSensorId() == sensorId) {

                iterator.remove();

                return "Reading deleted";
            }
        }

        throw new ReadingNotFoundException(
                "Reading not found with id: " + id);
    }

}