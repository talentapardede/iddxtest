package com.iddx;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class GlobalConfiguration {
    private EnvironmentConfiguration environmentConfiguration;
    private DriverConfiguration driverConfiguration;


    @Setter
    @Getter
    public static class EnvironmentConfiguration {
        private String env;

    }

    @Setter
    @Getter
    public static class DriverConfiguration {
        private String browser;
    }
}
