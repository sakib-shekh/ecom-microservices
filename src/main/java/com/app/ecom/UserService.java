package com.app.ecom;

import com.app.ecom.utility.User;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService
{
    private Long uniqueId=1L;
    private List<User> users=new ArrayList<User>();
    public List<User> addUser(User user)
    {
        user.setId(uniqueId++);
        users.add(user);
        return users;
    }
    public List<User> fetchAllUsers()
    {
        return users;
    }
    public Optional<User> fetchUser(long id)
    {
       return users.stream().filter(user->user.getId().equals(id)).findFirst();
    }
    public String updateUser(User user,Long id)
    {
        for(int i=0;i<users.size();i++)
        {
            if(users.get(i).getId().equals(id))
            {
                users.get(i).setFirstname(user.getFirstname());
                users.get(i).setLastname(user.getLastname());
                return "success";
            }
        }
        return "fails";
    }
}

