package edu.sc.bse3211.meetingplanner;

import static org.junit.Assert.*;

import org.junit.Test;

public class RoomTest {

    @Test
    public void testConstructorAndGetID() {
        Room r = new Room("A101");
        assertEquals("A101", r.getID());
    }

    @Test
    public void testAddMeetingAndIsBusy() throws TimeConflictException {
        Room r = new Room("B202");
        Meeting m = new Meeting(11, 5, 14, 15);
        m.setDescription("Team sync");
        r.addMeeting(m);
        assertTrue(r.isBusy(11, 5, 14, 15));
    }

    @Test
    public void testPrintAgendaMonth() {
        Room r = new Room("C303");
        String agenda = r.printAgenda(8);
        assertNotNull(agenda);
        assertTrue(agenda.contains("Agenda for 8"));
    }
}