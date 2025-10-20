package com.task1.kaiburr.model;

import java.util.Date;

public class TaskExecution {
    private Date startTime;
    private Date endTime;
    private String output;

    public TaskExecution() {
        this.startTime = new Date();
        this.endTime = new Date();
        this.output = "";
    }

    public TaskExecution(Date startTime, Date endTime, String output) {
        this.startTime = startTime != null ? startTime : new Date();
        this.endTime = endTime != null ? endTime : new Date();
        this.output = output != null ? output : "";
    }

    public Date getStartTime() {
        return startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public String getOutput() {
        return output;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime != null ? startTime : new Date();
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime != null ? endTime : new Date();
    }

    public void setOutput(String output) {
        this.output = output != null ? output : "";
    }

    public String toString() {
        return "TaskExecution{" +
                "startTime=" + startTime +
                ",endTime=" + endTime +
                ",output=" + output + '\'' +
                '}';
    }

}
