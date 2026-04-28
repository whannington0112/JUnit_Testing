package edu.sc.bse3211.meetingplanner;

import static org.junit.Assert.*;

import org.junit.Test;

public class OrganizationTest {

    @Test
    public void testGetEmployeesReturnsList() {
        Organization org = new Organization();
        assertNotNull(org.getEmployees());
        assertEquals(5, org.getEmployees().size());
    }

    @Test
    public void testGetRoomsReturnsList() {
        Organization org = new Organization();
        assertNotNull(org.getRooms());
        assertEquals(5, org.getRooms().size());
    }

    @Test
    public void testGetRoomExists() throws Exception {
        Organization org = new Organization();
        Room room = org.getRoom("LLT6A");
        assertNotNull(room);
        assertEquals("LLT6A", room.getID());
    }

    @Test(expected = Exception.class)
    public void testGetRoomNotExists() throws Exception {
        Organization org = new Organization();
        org.getRoom("NONEXISTENT");
    }

    @Test
    public void testGetEmployeeExists() throws Exception {
        Organization org = new Organization();
        Person p = org.getEmployee("Shema Collins");
        assertNotNull(p);
        assertEquals("Shema Collins", p.getName());
    }

    @Test(expected = Exception.class)
    public void testGetEmployeeNotExists() throws Exception {
        Organization org = new Organization();
        org.getEmployee("Unknown Person");
    }
}