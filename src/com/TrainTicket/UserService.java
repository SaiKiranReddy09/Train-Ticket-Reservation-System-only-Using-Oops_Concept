package com.TrainTicket;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserService {
	private final List<User> users=new ArrayList<>();
    private User currentUser=null;
    
    
    public boolean register(String name,String password,String email,String phone) {
    	if(findByUsername(name).isPresent()) {
    		return false;
    	}
    	users.add(new User(name,password,email,phone));
    	return true;
    }
    
    public boolean login(String name,String password) {
    	Optional<User> user=findByUsername(name);
    	if(user.isPresent()&&user.get().getPassword().equals(password)) {
    		currentUser=user.get();
    		return true;
    		
    	}
    	return false;
    }
    
    public void logout() {
    	currentUser=null;
    }
    
    public User getCurrentUser() {
    	return currentUser;
    }
    
    public Optional<User> findByUsername(String name){
    	return users.stream().filter(u->u.getName().equals(name)).findFirst();
    }
    
    
    public boolean updateProfile(int userId,String newEmail, String newPhone,String newPassword) {
    	for(User u :users) {
    		if(u.getId()==userId) {
    			if(newEmail !=null && !newEmail.isBlank()) u.setEmail(newEmail);
    			if(newPhone !=null && !newPhone.isBlank()) u.setEmail(newPhone);
    			if(newPassword !=null && !newPassword.isBlank()) u.setPassword(newPassword);
    			return true;
    		}
    	}
    	return false;
    }
    
    public void seedDemoUser() {
    	register("demo","demo123","demo@example.com","9999999999");
    }
    
    
}
