package com.pluralsight;

public class TVRemote {
    private String manufacturer,channelName;
    private int currentChannel,currentVolume,changeChannel,adjustVolume;
    private boolean turnOn,turnOff;

    public TVRemote(String manufacturer, String channelName, int currentChannel, int currentVolume, int changeChannel, int adjustVolume, boolean turnOn, boolean turnOff) {
        this.manufacturer = manufacturer;
        this.channelName = channelName;
        this.currentChannel = currentChannel;
        this.currentVolume = currentVolume;
        this.changeChannel = changeChannel;
        this.adjustVolume = adjustVolume;
        this.turnOn = turnOn;
        this.turnOff = turnOff;


    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getChannelName() {
        return channelName;
    }

    public int getCurrentChannel() {
        return currentChannel;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public int getChangeChannel() {
        return changeChannel;
    }

    public int getAdjustVolume() {
        return adjustVolume;
    }

    public boolean isTurnOn() {
        return turnOn;
    }

    public boolean isTurnOff() {
        return turnOff;
    }
}

