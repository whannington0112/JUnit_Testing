package edu.sc.bse3211.meetingplanner;

import static org.junit.Assert.*;

import org.junit.Test;

public class PersonTest {

    @Test
    public void testConstructorAndGetName() {
        Person p = new Person("Alice");
        assertEquals("Alice", p.getName());
    }

    @Test
    public void testAddMeetingAndIsBusy() throws TimeConflictException {
        Person p = new Person("Bob");
        Meeting m = new Meeting(10, 20, 9, 10);
        m.setDescription("Test");
        p.addMeeting(m);
        assertTrue(p.isBusy(10, 20, 9, 10));
    }

    @Test
    public void testPrintAgendaDay() {
        Person p = new Person("Charlie");
        String agenda = p.printAgenda(5, 15);
        assertNotNull(agenda);
        assertTrue(agenda.contains("Agenda for 5/15"));
    }
}