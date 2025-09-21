package com.Soumya.RestApi.Services;



import com.Soumya.RestApi.DTO.Person;

import java.util.List;

public interface PersonService {

    List<Person> getAllPersonData();

    List<Person> filterDataBasedOnGen(List<Person> personList);
}
