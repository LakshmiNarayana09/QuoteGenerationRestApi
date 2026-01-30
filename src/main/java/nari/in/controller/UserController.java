package nari.in.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import nari.in.dto.*;
import nari.in.service.QuoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import nari.in.entity.User;
import nari.in.service.UserService;

import java.util.List;


@RestController
public class UserController {
	
	@Autowired
	private UserService userService;

    @GetMapping("/countiries")
    public ResponseEntity<List<CountryDto>>  getCountry() {
        List<CountryDto> countries = userService.getCountries();
        return new ResponseEntity<>(countries, HttpStatus.OK);
    }
    @GetMapping("/states/{countryId}")
    public ResponseEntity<List<StateDto>>  getStates(@PathVariable Integer countryId) {
        List<StateDto> states = userService.getStates(countryId);
        return new ResponseEntity<>(states, HttpStatus.OK);
    }
    @GetMapping("/cities/{stateId}")
    public ResponseEntity<List<CityDto>>  getCities(@PathVariable Integer stateId) {
        List<CityDto> cities = userService.getCities(stateId);
        return new ResponseEntity<>(cities, HttpStatus.OK);
    }

    @GetMapping("/check-email/{email}")
    public ResponseEntity<String> checkEmail(@PathVariable String email) {
        Boolean emailUnique = userService.isEmailUnique(email);
        if (emailUnique) {
            return new ResponseEntity<>("UNQIUE", HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("DUPLICATE", HttpStatus.OK);
        }
    }
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody UserDto userDto){

        boolean register = userService.register(userDto);
        if(register){
            return new ResponseEntity<>("Registration Success", HttpStatus.OK);
        }
        return  new ResponseEntity<>("Registration Failed",HttpStatus.INTERNAL_SERVER_ERROR);
	}

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserDto userDto){

        UserDto user = userService.login(userDto.getEmail(), userDto.getPassword());

        if(user != null){
            return ResponseEntity.ok(user);
        }else{
            return  ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
        }
    }

    @PostMapping("/reset-pwd")
    public ResponseEntity<String> resetPwd(@RequestBody ResetPwdDto dto){
        Boolean pwd = userService.resetPwd(dto);
        if(pwd){
            return new ResponseEntity<>("Reset pwd updated success", HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Failed to reset the pwd",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/quote")
    public ResponseEntity<QuoteResponseDto> getQuote(){
        QuoteResponseDto quote = userService.getQoute();
        return new ResponseEntity<>(quote,HttpStatus.OK);
    }

}
