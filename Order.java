package com.klef.fsad.exam;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name="orders")
public class Order {

    @Id
    private int orderId;
    private String name;
    private Date date;
    private String status;

    public int getOrderId(){return orderId;}
    public void setOrderId(int orderId){this.orderId=orderId;}

    public String getName(){return name;}
    public void setName(String name){this.name=name;}

    public Date getDate(){return date;}
    public void setDate(Date date){this.date=date;}

    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}
}