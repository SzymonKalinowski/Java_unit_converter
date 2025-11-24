package com.example.backend.models;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

import java.util.Map;

@Data
public class SimpleUnitsDTO {

    private Units units;

    @Data
    public static class Units {
        @SerializedName("Angles")
        private Map<String, String> angles;

        @SerializedName("Surface")
        private Map<String, String> surface;

        @SerializedName("Data")
        private Map<String, String> data;

        @SerializedName("Energy")
        private Map<String, String> energy;

        @SerializedName("Strength")
        private Map<String, String> strength;

        @SerializedName("Fuel_economy")
        private Map<String, String> fuelEconomy;

        @SerializedName("Distance")
        private Map<String, String> distance;

        @SerializedName("Power")
        private Map<String, String> power;

        @SerializedName("Pressure")
        private Map<String, String> pressure;

        @SerializedName("Speed")
        private Map<String, String> speed;

        @SerializedName("Temperature")
        private Map<String, String> temperature;

        @SerializedName("Time")
        private Map<String, String> time;

        @SerializedName("Volume")
        private Map<String, String> volume;

        @SerializedName("Mass")
        private Map<String, String> mass;
    }
}