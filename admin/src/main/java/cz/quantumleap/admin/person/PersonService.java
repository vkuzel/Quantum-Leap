package cz.quantumleap.admin.person;

import cz.quantumleap.core.business.ServiceStub;
import cz.quantumleap.core.person.PersonDao;
import cz.quantumleap.core.person.domain.Person;
import cz.quantumleap.core.security.Authenticator;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.validation.Errors;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static java.util.Collections.synchronizedMap;
import static java.util.Objects.requireNonNull;

@Service
public class PersonService extends ServiceStub<Person> {

    private final Authenticator authenticator = new Authenticator();
    private final Map<Authentication, Person> cache = synchronizedMap(new HashMap<>());

    private final PersonDao personDao;

    public PersonService(PersonDao personDao) {
        super(Person.class, personDao, personDao, personDao);
        this.personDao = personDao;
    }

    public Person fetchByAuthentication(Authentication authentication) {
        requireNonNull(authentication);

        var person = cache.get(authentication);
        if (person != null) return person;

        synchronized (cache) {
            var email = authenticator.getAuthenticationEmail(authentication);
            person = personDao.fetchByEmail(email);
            cache.put(authentication, person);
            return person;
        }
    }

    @Override
    public Person save(Person person, Errors errors) {
        var existingPerson = personDao.fetchByEmail(person.getEmail());
        if (existingPerson != null && !Objects.equals(existingPerson.getId(), person.getId())) {
            errors.rejectValue("email", "admin.table.core.person.email.unique");
        }

        if (errors.hasErrors()) {
            return person;
        } else {
            return super.save(person, errors);
        }
    }
}
