package com.example.journalAPP.api.resource;
import java.util.List;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class WeatherResponse {
    private Location location;
//
//    private Current current;
//
    @Data
    @Getter
    @Setter
    public class Location {
        private String name;

        private String region;

        private String country;

        private Double lat;

        private Double lon;

        @JsonProperty("tz_id")
        private String tzId;

        @JsonProperty("localtime_epoch")
        private Integer localtimeEpoch;

        private String localtime;
    }

//    @Data
//    @Getter
//    @Setter
//    public static class Condition {
//        private String text;
//
//        private String icon;
//
//        private Integer code;
//    }
//
//    @Data
//    public static class Current {
//        @JsonProperty("last_updated_epoch")
//        private Integer lastUpdatedEpoch;
//
//        @JsonProperty("last_updated")
//        private String lastUpdated;
//
//        @JsonProperty("temp_c")
//        private Double tempC;
//
//        @JsonProperty("temp_f")
//        private Double tempF;
//
//        @JsonProperty("is_day")
//        private Integer isDay;
//
//        private Condition condition;
//    }

}
