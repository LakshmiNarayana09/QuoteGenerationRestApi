package nari.in.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import nari.in.entity.User;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Integer>{

    public boolean existsByEmail(String email);

    public User findByEmailAndPwd(String email,String pwd);

    public User findByEmail(String email);

}
