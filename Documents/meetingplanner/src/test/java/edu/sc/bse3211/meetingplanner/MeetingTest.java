package edu.sc.bse3211.meetingplanner;

import static org.junit.Assert.*;

import org.junit.Test;

public class MeetingTest {

    @Test
    public void testConstructorAndGetters() {
        Meeting m = new Meeting(5, 10, 14, 16);
        assertEquals(5, m.getMonth());
        assertEquals(10, m.getDay());
        assertEquals(14, m.getStartTime());
        assertEquals(16, m.getEndTime());
        assertNull(m.getDescription());
    }

    @Test
    public void testSetDescription() {
        Meeting m = new Meeting(3, 20);
        m.setDescription("Test meeting");
        assertEquals("Test meeting", m.getDescription());
    }

    @Test
    public void testWholeDayConstructor() {
        Meeting m = new Meeting(2, 16, "Holiday");
        assertEquals(0, m.getStartTime());
        assertEquals(23, m.getEndTime());
        assertEquals("Holiday", m.getDescription());
    }

    @Test(expected = NullPointerException.class)
    public void testToStringWithoutRoomCrashes() {
        Meeting m = new Meeting(1, 1, 9, 10);
        m.toString(); // will crash because room is null -> NPE (bug)
    }
}