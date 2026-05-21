package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table (name = "tasks")

public class TaskEntity {

    @Id
    @Column(name = "task_id")
    private String taskId;

    @Column( name = "agent_type", nullable = false)
    private String agentType;

    @Column(name = "payload_size_kb")
    private int payloadSizeInKb;

    @Column(name = "is_urgent")
    private boolean isUrgent;
    //Standard no-argument constructor required by Hibernate behind the scenes
    public TaskEntity(){}
    //constructor to easily create records in our main application
    public TaskEntity(String taskId, String agentType, int payloadSizeInKb, boolean isUrgent){
        this.taskId = taskId;
        this.agentType = agentType;
        this.payloadSizeInKb = payloadSizeInKb;
        this.isUrgent = isUrgent;
    }
    //Standard Getters (Hibernate uses these to read data from the object to write into the DB)
    public String getTaskId(){ return taskId;}
    public String getAgentType(){ return agentType;}
    public int getPayloadSizeInKb(){ return payloadSizeInKb;}
    public boolean getIsUrgent(){ return isUrgent;}

}
