package org.example;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.Arrays;
import java.util.List;

@Path("/shooter")
public class ShooterResource {

    static ShootersRepository repo = new ShootersRepository();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Shooters> getShooter() {
        return repo.getShooters();
    }

    @GET
    @Path("{id}")
    @Produces({MediaType.APPLICATION_JSON,MediaType.APPLICATION_XML})
    public Shooters getShoote(@PathParam("id") int id) {
        return repo.getShooter(id);
    }

    @POST
    @Path("shoot")
    @Produces(MediaType.APPLICATION_JSON)
    @jakarta.ws.rs.Consumes(MediaType.APPLICATION_JSON)
    public Shooters createShooter(Shooters s) {
        repo.add(s);
        return s;
    }
}
/*
* Yep bro. For Java backend/Spring Boot, you don't need a 50-page JDBC theory. Learn these core syntax + concepts.

JDBC — Short Masterclass
1. JDBC Flow
Java
 ↓
Connection
 ↓
PreparedStatement
 ↓
Execute SQL
 ↓
ResultSet
 ↓
Close
2. Connection
String url = "jdbc:mysql://localhost:3306/mydb";
String user = "root";
String password = "1234";


Connection con =
    DriverManager.getConnection(url, user, password);

Imports:

import java.sql.*;
3. SELECT
String sql = "SELECT * FROM shooters WHERE id = ?";


PreparedStatement ps = con.prepareStatement(sql);


ps.setInt(1, 5);


ResultSet rs = ps.executeQuery();


while (rs.next()) {
    int id = rs.getInt("id");
    String name = rs.getString("name");


    System.out.println(id + " " + name);
}
Remember:
executeQuery()

→ SELECT

4. INSERT
String sql = "INSERT INTO shooters(name, aura) VALUES (?, ?)";


PreparedStatement ps = con.prepareStatement(sql);


ps.setString(1, "Nikku");
ps.setInt(2, 100);


int rows = ps.executeUpdate();
5. UPDATE
String sql = "UPDATE shooters SET aura = ? WHERE id = ?";


PreparedStatement ps = con.prepareStatement(sql);


ps.setInt(1, 200);
ps.setInt(2, 5);


ps.executeUpdate();
6. DELETE
String sql = "DELETE FROM shooters WHERE id = ?";


PreparedStatement ps = con.prepareStatement(sql);


ps.setInt(1, 5);


ps.executeUpdate();
Remember:
executeUpdate()

→ INSERT, UPDATE, DELETE

7. PreparedStatement ⭐

This is the one you should prefer.

PreparedStatement ps =
    con.prepareStatement(
        "SELECT * FROM users WHERE id = ?"
    );


ps.setInt(1, id);

Common setters:

ps.setInt(1, 10);
ps.setString(2, "John");
ps.setDouble(3, 99.5);
ps.setBoolean(4, true);

Why?

Prevents SQL injection
Cleaner parameter handling
Better for repeated queries
8. ResultSet ⭐
ResultSet rs = ps.executeQuery();


while (rs.next()) {
    System.out.println(rs.getInt("id"));
    System.out.println(rs.getString("name"));
}

Common getters:

getInt()
getString()
getDouble()
getBoolean()
getDate()
9. Try-with-resources ⭐

Use this in real code:

try (
    Connection con = DriverManager.getConnection(url, user, password);
    PreparedStatement ps = con.prepareStatement(sql)
) {


    ps.setInt(1, id);


    try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            // process data
        }
    }


} catch (SQLException e) {
    e.printStackTrace();
}

It automatically closes resources.*/

