package nari.in.service;

import nari.in.dto.*;
import nari.in.entity.City;
import nari.in.entity.Country;
import nari.in.entity.State;
import nari.in.entity.User;
import nari.in.repo.CityRepo;
import nari.in.repo.CountryRepo;
import nari.in.repo.StateRepo;
import nari.in.repo.UserRepo;
import nari.in.service.UserService;
import nari.in.utils.PasswordUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;


@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepo userRepo;

    @Autowired
    private CountryRepo countryRepo;

    @Autowired
    private StateRepo stateRepo;

    @Autowired
    private CityRepo cityRepo;

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private EmailService emailService;

    @Autowired
    private QuoteService quoteService;


    @Override
    public List<CountryDto> getCountries() {
        List<CountryDto> countries = countryRepo.findAll().stream()
                .map(country -> mapper.map(country, CountryDto.class))
                .toList();
        return countries;
    }

    @Override
    public List<StateDto> getStates(Integer countryId) {
        List<StateDto> states = stateRepo.findByCountryCountryId(countryId).stream()
                .map(state -> mapper.map(state, StateDto.class))
                .toList();
        return states;
    }

    @Override
    public List<CityDto> getCities(Integer stateId) {
        List<CityDto> cities = cityRepo.findByStateStateId(stateId).stream()
                .map(city -> mapper.map(city, CityDto.class))
                .toList();
        return cities;
    }

    @Override
    public boolean register(UserDto userDto) {

        User user = mapper.map(userDto, User.class);

        String randomPwd = PasswordUtils.generateRandomPassword(6);

        user.setPwd(randomPwd);
        user.setPwdUpdated("NO");

        Country country = countryRepo.findById(userDto.getCountryId()).orElseThrow();
        State state = stateRepo.findById(userDto.getStateId()).orElseThrow();
        City city = cityRepo.findById(userDto.getCityId()).orElseThrow();

        user.setCountry(country);
        user.setState(state);
        user.setCity(city);

        User saveUser = userRepo.save(user);

        if(saveUser.getId() != null){
            String subject = "Your account has been created";
            String body = "<h1> Your login Pwd is: </h1>"+randomPwd;
            emailService.sendEmail(saveUser.getEmail(), subject, body);
            return true;
        }

        return false;
    }


    @Override
    public Boolean isEmailUnique(String email) {
        return !userRepo.existsByEmail(email);
    }

    @Override
    public UserDto login(String email, String pwd) {
        User user = userRepo.findByEmailAndPwd(email, pwd);
        if(user != null){
           return mapper.map(user, UserDto.class);
        }
        return null;
    }

    @Override
    public Boolean resetPwd(ResetPwdDto resetPwdDto) {

        User user = userRepo.findByEmail(resetPwdDto.getEmail());
        if(user != null){
            user.setPwd(resetPwdDto.getNewPwd());
            user.setPwdUpdated("YES");
        }

        return null;
    }



    @Override
    public QuoteResponseDto getQoute() {
        String url = "https://dummyjson.com/quotes/random";
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<QuoteResponseDto> entity = restTemplate.getForEntity(url, QuoteResponseDto.class);
        return entity.getBody();
    }
}




