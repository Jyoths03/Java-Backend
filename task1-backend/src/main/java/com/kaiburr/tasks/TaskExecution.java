package com.kaiburr.tasks;
import java.util.Date;
public class TaskExecution {
    private Date startTime;
    private Date endTime;
    private String output;
    public Date getStartTime(){return startTime;} public void setStartTime(Date d){this.startTime=d;}
    public Date getEndTime(){return endTime;} public void setEndTime(Date d){this.endTime=d;}
    public String getOutput(){return output;} public void setOutput(String o){this.output=o;}
}