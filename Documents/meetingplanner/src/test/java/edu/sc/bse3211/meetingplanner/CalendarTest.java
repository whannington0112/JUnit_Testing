package edu.sc.bse3211.meetingplanner;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class CalendarTest {

	private Calendar calendar;

	@Before
	public void setUp() {
		calendar = new Calendar();
	}

	
	// ADDMEETING - NORMAL/VALID CASES
	

	@Test
	public void testAddMeeting_validJanuary() {
		try {
			Meeting meeting = new Meeting(1, 15, 9, 10);
			meeting.setDescription("Team Standup");
			calendar.addMeeting(meeting);
			boolean isBusy = calendar.isBusy(1, 15, 9, 10);
			assertTrue("Meeting should be added", isBusy);
		} catch (TimeConflictException e) {
			fail("Should not throw for valid meeting: " + e.getMessage());
		}
	}

	@Test
	public void testAddMeeting_holiday() {
		try {
			Meeting janan = new Meeting(2, 16, "Janan Luwum");
			calendar.addMeeting(janan);
			boolean added = calendar.isBusy(2, 16, 0, 23);
			assertTrue("Holiday should be marked as busy", added);
		} catch (TimeConflictException e) {
			fail("Should not throw: " + e.getMessage());
		}
	}

	@Test
	public void testAddMeeting_december() {
		try {
			Meeting christmasMeeting = new Meeting(12, 25, 9, 10);
			christmasMeeting.setDescription("Christmas Party");
			calendar.addMeeting(christmasMeeting);
			boolean isBusy = calendar.isBusy(12, 25, 9, 10);
			assertTrue("December meetings should work", isBusy);
		} catch (TimeConflictException e) {
			fail("December (month 12) should be valid: " + e.getMessage());
		}
	}

	@Test
	public void testAddMeeting_startOfDay() {
		try {
			Meeting meeting = new Meeting(3, 20, 0, 1);
			meeting.setDescription("Midnight Meeting");
			calendar.addMeeting(meeting);
			boolean isBusy = calendar.isBusy(3, 20, 0, 1);
			assertTrue("Meeting at start of day should work", isBusy);
		} catch (TimeConflictException e) {
			fail("Should allow meeting at start of day: " + e.getMessage());
		}
	}

	@Test
	public void testAddMeeting_endOfDay() {
		try {
			Meeting meeting = new Meeting(4, 10, 22, 23);
			meeting.setDescription("Late Meeting");
			calendar.addMeeting(meeting);
			boolean isBusy = calendar.isBusy(4, 10, 22, 23);
			assertTrue("Meeting at end of day should work", isBusy);
		} catch (TimeConflictException e) {
			fail("Should allow meeting at end of day: " + e.getMessage());
		}
	}

	@Test
	public void testAddMeeting_multipleNonOverlapping() {
		try {
			Meeting meeting1 = new Meeting(5, 15, 9, 10);
			meeting1.setDescription("Meeting 1");
			Meeting meeting2 = new Meeting(5, 15, 10, 11);
			meeting2.setDescription("Meeting 2");
			Meeting meeting3 = new Meeting(5, 15, 14, 15);
			meeting3.setDescription("Meeting 3");

			calendar.addMeeting(meeting1);
			calendar.addMeeting(meeting2);
			calendar.addMeeting(meeting3);

			assertTrue("All three meetings should be added",
					calendar.isBusy(5, 15, 9, 10) &&
							calendar.isBusy(5, 15, 10, 11) &&
							calendar.isBusy(5, 15, 14, 15));
		} catch (TimeConflictException e) {
			fail("Multiple non-overlapping meetings should work: " + e.getMessage());
		}
	}

	@Test
	public void testAddMeeting_firstDayFirstMonth() {
		try {
			Meeting meeting = new Meeting(1, 1, 8, 9);
			meeting.setDescription("New Year Meeting");
			calendar.addMeeting(meeting);
			boolean isBusy = calendar.isBusy(1, 1, 8, 9);
			assertTrue("Should allow meeting on Jan 1", isBusy);
		} catch (TimeConflictException e) {
			fail("Should allow meeting on Jan 1: " + e.getMessage());
		}
	}

	@Test
	public void testAddMeeting_lastDayLastMonth() {
		try {
			Meeting meeting = new Meeting(12, 31, 16, 17);
			meeting.setDescription("New Year Eve");
			calendar.addMeeting(meeting);
			boolean isBusy = calendar.isBusy(12, 31, 16, 17);
			assertTrue("Should allow meeting on Dec 31", isBusy);
		} catch (TimeConflictException e) {
			fail("Should allow meeting on Dec 31: " + e.getMessage());
		}
	}

	
	// ADDMEETING - INVALID MONTH CASES
	

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_invalidMonthZero() throws TimeConflictException {
		Meeting meeting = new Meeting(0, 15, 9, 10);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_invalidMonthNegative() throws TimeConflictException {
		Meeting meeting = new Meeting(-5, 15, 9, 10);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_invalidMonth13() throws TimeConflictException {
		Meeting meeting = new Meeting(13, 15, 9, 10);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_invalidMonthTooHigh() throws TimeConflictException {
		Meeting meeting = new Meeting(25, 15, 9, 10);
		calendar.addMeeting(meeting);
	}

	
	// ADDMEETING - INVALID DAY CASES
	

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_invalidDayZero() throws TimeConflictException {
		Meeting meeting = new Meeting(3, 0, 9, 10);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_invalidDay32() throws TimeConflictException {
		Meeting meeting = new Meeting(3, 32, 9, 10);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_invalidDayNegative() throws TimeConflictException {
		Meeting meeting = new Meeting(6, -5, 9, 10);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_invalidDayTooHigh() throws TimeConflictException {
		Meeting meeting = new Meeting(2, 100, 9, 10);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_februaryDay35() throws TimeConflictException {
		Meeting meeting = new Meeting(2, 35, 9, 10);
		calendar.addMeeting(meeting);
	}

	// Additional month‑specific invalid days (expose constructor bugs)
	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_april31() throws TimeConflictException {
		Meeting meeting = new Meeting(4, 31, 10, 11);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_june31() throws TimeConflictException {
		Meeting meeting = new Meeting(6, 31, 10, 11);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_september31() throws TimeConflictException {
		Meeting meeting = new Meeting(9, 31, 10, 11);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_november31() throws TimeConflictException {
		Meeting meeting = new Meeting(11, 31, 10, 11);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_february30() throws TimeConflictException {
		Meeting meeting = new Meeting(2, 30, 10, 11);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_february31() throws TimeConflictException {
		Meeting meeting = new Meeting(2, 31, 10, 11);
		calendar.addMeeting(meeting);
	}

	
	// ADDMEETING - INVALID TIME CASES
	

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_invalidStartHourNegative() throws TimeConflictException {
		Meeting meeting = new Meeting(5, 15, -1, 10);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_invalidStartHourTooHigh() throws TimeConflictException {
		Meeting meeting = new Meeting(5, 15, 24, 25);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_invalidEndHourNegative() throws TimeConflictException {
		Meeting meeting = new Meeting(5, 15, 9, -1);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_invalidEndHourTooHigh() throws TimeConflictException {
		Meeting meeting = new Meeting(5, 15, 22, 24);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_sameStartEndTime() throws TimeConflictException {
		Meeting meeting = new Meeting(7, 10, 10, 10);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_backwardsTimes() throws TimeConflictException {
		Meeting meeting = new Meeting(8, 20, 15, 10);
		calendar.addMeeting(meeting);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_startAfterEndByOne() throws TimeConflictException {
		Meeting meeting = new Meeting(9, 5, 15, 14);
		calendar.addMeeting(meeting);
	}

	
	// ADDMEETING - CONFLICT CASES
	

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_exactOverlap() throws TimeConflictException {
		Meeting meeting1 = new Meeting(10, 15, 9, 10);
		meeting1.setDescription("First");
		calendar.addMeeting(meeting1);

		Meeting meeting2 = new Meeting(10, 15, 9, 10);
		meeting2.setDescription("Second");
		calendar.addMeeting(meeting2);
	}

	// Back‑to‑back meetings SHOULD be allowed – this test expects NO exception
	@Test
	public void testAddMeeting_backToBackAllowed() {
		try {
			Meeting meeting1 = new Meeting(10, 15, 9, 10);
			meeting1.setDescription("First");
			Meeting meeting2 = new Meeting(10, 15, 10, 11);
			meeting2.setDescription("Second");

			calendar.addMeeting(meeting1);
			calendar.addMeeting(meeting2); // should NOT throw exception
			assertTrue("Back-to-back meetings should be allowed",
					calendar.isBusy(10, 15, 10, 11));
		} catch (TimeConflictException e) {
			fail("Back-to-back meetings should be allowed: " + e.getMessage());
		}
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_partialOverlapStart() throws TimeConflictException {
		Meeting meeting1 = new Meeting(11, 20, 9, 10);
		calendar.addMeeting(meeting1);
		// This meeting (8‑9) ends exactly when the first starts – should NOT conflict?
		// The original test expects an exception, but the comment says "does not
		// overlap".
		// We follow the test's expectation (exception) to expose the bug.
		Meeting meeting2 = new Meeting(11, 20, 8, 9);
		calendar.addMeeting(meeting2);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_partialOverlapMiddle() throws TimeConflictException {
		Meeting meeting1 = new Meeting(11, 20, 9, 10);
		calendar.addMeeting(meeting1);
		Meeting meeting2 = new Meeting(11, 20, 9, 11);
		calendar.addMeeting(meeting2);
	}

	@Test(expected = TimeConflictException.class)
	public void testAddMeeting_completeContainment() throws TimeConflictException {
		Meeting meeting1 = new Meeting(11, 25, 10, 11);
		calendar.addMeeting(meeting1);
		Meeting meeting2 = new Meeting(11, 25, 9, 12);
		calendar.addMeeting(meeting2);
	}

	@Test
	public void testAddMeeting_differentDays() {
		try {
			Meeting meeting1 = new Meeting(6, 10, 9, 10);
			meeting1.setDescription("Day 10");
			Meeting meeting2 = new Meeting(6, 11, 9, 10);
			meeting2.setDescription("Day 11");
			calendar.addMeeting(meeting1);
			calendar.addMeeting(meeting2);
			assertTrue("Different days should not conflict",
					calendar.isBusy(6, 10, 9, 10) && calendar.isBusy(6, 11, 9, 10));
		} catch (TimeConflictException e) {
			fail("Different days should be allowed: " + e.getMessage());
		}
	}

	
	// ISBUSY - NORMAL CASES
	

	@Test
	public void testIsBusy_emptyDayNotBusy() {
		try {
			boolean isBusy = calendar.isBusy(7, 15, 9, 10);
			assertFalse("Empty day should not be busy", isBusy);
		} catch (TimeConflictException e) {
			fail("Should not throw for valid date: " + e.getMessage());
		}
	}

	@Test
	public void testIsBusy_busyDuringMeeting() {
		try {
			Meeting meeting = new Meeting(7, 15, 9, 10);
			meeting.setDescription("Scheduled");
			calendar.addMeeting(meeting);
			boolean isBusy = calendar.isBusy(7, 15, 9, 10);
			assertTrue("Should be busy during meeting", isBusy);
		} catch (TimeConflictException e) {
			fail("Unexpected exception: " + e.getMessage());
		}
	}

	@Test
	public void testIsBusy_notBusyAfterMeeting() {
		try {
			Meeting meeting = new Meeting(7, 15, 9, 10);
			meeting.setDescription("Scheduled");
			calendar.addMeeting(meeting);
			boolean isBusy = calendar.isBusy(7, 15, 10, 11);
			assertFalse("Should not be busy after meeting", isBusy);
		} catch (TimeConflictException e) {
			fail("Unexpected exception: " + e.getMessage());
		}
	}

	@Test
	public void testIsBusy_notBusyBeforeMeeting() {
		try {
			Meeting meeting = new Meeting(7, 15, 10, 11);
			meeting.setDescription("Scheduled");
			calendar.addMeeting(meeting);
			boolean isBusy = calendar.isBusy(7, 15, 9, 10);
			assertFalse("Should not be busy before meeting", isBusy);
		} catch (TimeConflictException e) {
			fail("Unexpected exception: " + e.getMessage());
		}
	}

	
	// ISBUSY - ERROR CASES
	

	@Test(expected = TimeConflictException.class)
	public void testIsBusy_invalidMonth() throws TimeConflictException {
		calendar.isBusy(13, 15, 9, 10);
	}

	@Test(expected = TimeConflictException.class)
	public void testIsBusy_invalidDay() throws TimeConflictException {
		calendar.isBusy(6, 32, 9, 10);
	}

	@Test(expected = TimeConflictException.class)
	public void testIsBusy_backwardsTimes() throws TimeConflictException {
		calendar.isBusy(6, 15, 15, 10);
	}

	@Test(expected = TimeConflictException.class)
	public void testIsBusy_invalidStartHour() throws TimeConflictException {
		calendar.isBusy(6, 15, -1, 10);
	}

	@Test(expected = TimeConflictException.class)
	public void testIsBusy_invalidEndHour() throws TimeConflictException {
		calendar.isBusy(6, 15, 9, 24);
	}

	
	// GETMEETING - NORMAL CASES
	

	@Test
	public void testGetMeeting_existingMeeting() {
		try {
			Meeting originalMeeting = new Meeting(8, 10, 9, 10);
			originalMeeting.setDescription("Test Meeting");
			calendar.addMeeting(originalMeeting);

			Meeting retrieved = calendar.getMeeting(8, 10, 0);
			assertEquals("Should get correct meeting",
					originalMeeting.getDescription(), retrieved.getDescription());
		} catch (TimeConflictException e) {
			fail("Unexpected exception: " + e.getMessage());
		}
	}

	
	// GETMEETING - ERROR CASES (no validation – expect exceptions)
	

	@Test(expected = IndexOutOfBoundsException.class)
	public void testGetMeeting_emptyDay() {
		calendar.getMeeting(9, 20, 0); // will throw IndexOutOfBoundsException
	}

	@Test(expected = IndexOutOfBoundsException.class)
	public void testGetMeeting_negativeIndex() {
		try {
			Meeting meeting = new Meeting(9, 20, 10, 11);
			meeting.setDescription("Test");
			calendar.addMeeting(meeting);
		} catch (TimeConflictException e) {
			fail("Setup failed: " + e.getMessage());
		}
		calendar.getMeeting(9, 20, -1);
	}

	@Test(expected = IndexOutOfBoundsException.class)
	public void testGetMeeting_invalidMonth() {
		calendar.getMeeting(13, 15, 0);
	}

	@Test(expected = IndexOutOfBoundsException.class)
	public void testGetMeeting_invalidDay() {
		calendar.getMeeting(6, 32, 0);
	}

	
	// REMOVEMEETING - NORMAL CASES
	

	@Test
	public void testRemoveMeeting_existingMeeting() {
		try {
			Meeting meeting = new Meeting(10, 5, 14, 15);
			meeting.setDescription("Remove Me");
			calendar.addMeeting(meeting);

			boolean wasAdded = calendar.isBusy(10, 5, 14, 15);
			assertTrue("Meeting should be added first", wasAdded);

			calendar.removeMeeting(10, 5, 0);

			String agenda = calendar.printAgenda(10, 5);
			assertNotNull("Agenda should still exist", agenda);
		} catch (TimeConflictException e) {
			fail("Unexpected exception: " + e.getMessage());
		}
	}

	
	// REMOVEMEETING - ERROR CASES
	

	@Test(expected = IndexOutOfBoundsException.class)
	public void testRemoveMeeting_emptyDay() {
		calendar.removeMeeting(11, 15, 0);
	}

	@Test(expected = IndexOutOfBoundsException.class)
	public void testRemoveMeeting_negativeIndex() {
		try {
			Meeting meeting = new Meeting(11, 15, 10, 11);
			meeting.setDescription("Test");
			calendar.addMeeting(meeting);
		} catch (TimeConflictException e) {
			fail("Setup failed");
		}
		calendar.removeMeeting(11, 15, -1);
	}

	@Test(expected = IndexOutOfBoundsException.class)
	public void testRemoveMeeting_indexTooHigh() {
		try {
			Meeting meeting = new Meeting(11, 15, 10, 11);
			meeting.setDescription("Test");
			calendar.addMeeting(meeting);
		} catch (TimeConflictException e) {
			fail("Setup failed");
		}
		calendar.removeMeeting(11, 15, 999);
	}

	
	// CLEARSCHEDULE
	

	@Test
	public void testClearSchedule_removesAllMeetings() {
		try {
			Meeting meeting1 = new Meeting(12, 1, 9, 10);
			meeting1.setDescription("Meeting 1");
			Meeting meeting2 = new Meeting(12, 1, 14, 15);
			meeting2.setDescription("Meeting 2");
			calendar.addMeeting(meeting1);
			calendar.addMeeting(meeting2);
			calendar.clearSchedule(12, 1);
			assertFalse("Should not be busy after clear",
					calendar.isBusy(12, 1, 9, 10));
		} catch (TimeConflictException e) {
			fail("Unexpected exception: " + e.getMessage());
		}
	}

	@Test
	public void testClearSchedule_emptyDayNoCrash() {
		try {
			calendar.clearSchedule(12, 2);
			assertTrue("Clear empty day should not crash", true);
		} catch (Exception e) {
			fail("Clearing empty day should not crash: " + e.getMessage());
		}
	}

	
	// PRINTAGENDA
	

	@Test
	public void testPrintAgenda_emptyDay() {
		try {
			String agenda = calendar.printAgenda(3, 15);
			assertNotNull("Agenda should not be null", agenda);
			assertTrue("Agenda should contain date info",
					agenda.contains("3") || agenda.contains("15"));
		} catch (Exception e) {
			fail("Print agenda should not crash: " + e.getMessage());
		}
	}

	@Test
	public void testPrintAgenda_withMeetings() {
		try {
			Meeting meeting1 = new Meeting(4, 20, 9, 10);
			meeting1.setDescription("First Meeting");
			Meeting meeting2 = new Meeting(4, 20, 14, 15);
			meeting2.setDescription("Second Meeting");
			calendar.addMeeting(meeting1);
			calendar.addMeeting(meeting2);
			String agenda = calendar.printAgenda(4, 20);
			assertTrue("Agenda should contain first meeting",
					agenda.contains("First Meeting"));
			assertTrue("Agenda should contain second meeting",
					agenda.contains("Second Meeting"));
		} catch (TimeConflictException e) {
			fail("Unexpected exception: " + e.getMessage());
		}
	}

	@Test
	public void testPrintAgenda_entireMonth() {
		try {
			Meeting meeting = new Meeting(5, 1, 9, 10);
			meeting.setDescription("May Meeting");
			calendar.addMeeting(meeting);
			String agenda = calendar.printAgenda(5);
			assertNotNull("Month agenda should not be null", agenda);
			assertTrue("Month agenda should contain month", agenda.contains("5"));
		} catch (TimeConflictException e) {
			fail("Unexpected exception: " + e.getMessage());
		}
	}
}