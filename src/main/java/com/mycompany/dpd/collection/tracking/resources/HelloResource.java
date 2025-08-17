/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dpd.collection.tracking.resources;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


/**
 *
 * @author sreen
 */
@Path("/hello")
public class HelloResource {
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String sayHello() {
        return "Hello from Payara + Sreenikhil";
    }
    
    @GET
    @Path("/connect") 
    @Produces(MediaType.TEXT_PLAIN)
    public String connectToDB(){
      String dbName = "dpd_collections";
      String dbUserName = "root";
      String dbPassword = "qlnKLO_1962";
      String connectionString = "jdbc:mysql://localhost/" + dbName + "?user=" + dbUserName + "&password=" + dbPassword + "&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";


        try (Connection conn = DriverManager.getConnection(connectionString)) {
            if (conn != null && !conn.isClosed()) {
                return "Connected to MySQL database successfully!";
            } else {
                return "Failed to make connection!";
            }
        } catch (SQLException e) {
            return String.valueOf("Faild to connect:" + e.getMessage());
        }
    }
}
