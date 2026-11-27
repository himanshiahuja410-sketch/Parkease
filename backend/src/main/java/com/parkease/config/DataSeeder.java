package com.parkease.config;
import com.parkease.entity.*; import com.parkease.entity.Role; import com.parkease.repository.*; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.*; import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration
public class DataSeeder {
 @Bean CommandLineRunner seed(UserRepository users,LocationRepository locations,SlotRepository slots,PasswordEncoder encoder){
  return args->{
   if(!users.existsByEmail("admin@parkease.com")){User admin=new User("ParkEase Admin","admin@parkease.com","+910000000000",encoder.encode("Admin@123"));admin.setRole(Role.ADMIN);users.save(admin);}
   if(locations.count()==0){
    addLocation(locations,slots,"Central Parking - MP Nagar","MP Nagar, Bhopal",20,20,"Open 24/7");
    addLocation(locations,slots,"DB City Mall Parking","DB City Mall, Bhopal",30,20,"8 AM - 11 PM");
    addLocation(locations,slots,"Railway Station Parking","Bhopal Railway Station",15,20,"Open 24/7");
   }
  };
 }
 private void addLocation(LocationRepository lr,SlotRepository sr,String name,String address,double price,int count,String hours){ParkingLocation l=lr.save(new ParkingLocation(name,address,price,count,hours));for(int i=1;i<=count;i++)sr.save(new ParkingSlot(l,"A"+String.format("%02d",i)));}
}