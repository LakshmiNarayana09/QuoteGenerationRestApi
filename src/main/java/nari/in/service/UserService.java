package nari.in.service;

import nari.in.dto.*;
import nari.in.entity.User;

import java.util.List;

public interface UserService {



    public List<CountryDto> getCountries();

    public List<StateDto> getStates(Integer countryId);

    public List<CityDto> getCities(Integer stateId);

	public boolean register(UserDto userDto);

    public Boolean isEmailUnique(String email);

    public UserDto login(String email, String pwd);

    public Boolean resetPwd(ResetPwdDto resetPwdDto);

    public QuoteResponseDto getQoute();



}
