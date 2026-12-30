package workshop.person.control;

import workshop.person.entity.PersonEntity;

public class PersonManager {
    public static void main(String[] args) {
        PersonEntity [] persons = new PersonEntity[2];

        persons[0] = new PersonEntity("홍길동", "0501011345789", "서울시 강남구", "031-1234-5678");
        persons[1] = new PersonEntity("김길동", "0205081010607", "서울시 강북구", "02-9876-5432");
        
        for(PersonEntity person : persons) {
            System.out.println(person.getName() + " " + person.getGender() + " " + person.getSsn() + " " + person.getAddress() + " " + person.getPhone());
        }
    }
}
