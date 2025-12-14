package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        Assertions.assertEquals(1, mondaySessions.size());

        //Проверить, что за вторник не вернулось занятий
        List<TrainingSession> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        Assertions.assertEquals(0, tuesdaySessions.size());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        Assertions.assertEquals(1, mondaySessions.size());

        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        List<TrainingSession> thursdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        Assertions.assertEquals(2, thursdaySessions.size());
        Assertions.assertEquals(thursdayChildTrainingSession, thursdaySessions.get(0));
        Assertions.assertEquals(thursdayAdultTrainingSession, thursdaySessions.get(1));

        // Проверить, что за вторник не вернулось занятий
        List<TrainingSession> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        Assertions.assertEquals(0, tuesdaySessions.size());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        List<TrainingSession> mondaySessionsAt13 = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        Assertions.assertEquals(1, mondaySessionsAt13.size());

        //Проверить, что за понедельник в 14:00 не вернулось занятий
        List<TrainingSession> mondaySessionsAt14 = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        Assertions.assertEquals(0, mondaySessionsAt14.size());
    }

    //Дальше добавленные мною тесты

    @Test //1
    void testGetTrainingSessionsForDayAndTimeAtSameTime() {
        Timetable timetable = new Timetable();

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);

        Coach childCoach = new Coach("Васильев", "Николай", "Сергеевич");
        Coach adultCoach = new Coach("Васильев", "Сергей", "Николаевич");

        TrainingSession session1 = new TrainingSession(groupChild, childCoach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession session2 = new TrainingSession(groupAdult, adultCoach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(session1);
        timetable.addNewTrainingSession(session2);

        //Проверить, что за понедельник в 13:00 вернулось 2 занятия
        List<TrainingSession> mondaySessionsAt13 = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        Assertions.assertEquals(2, mondaySessionsAt13.size());

        //Проверить, что оба занятия есть в расписании
        Assertions.assertTrue(mondaySessionsAt13.contains(session1));
        Assertions.assertTrue(mondaySessionsAt13.contains(session2));

        //Проверить, что за понедельник в 14:00 не вернулось занятий
        List<TrainingSession> mondaySessionsAt14 = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        Assertions.assertEquals(0, mondaySessionsAt14.size());
    }

    @Test //2
    void testSessionsOrder() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        TrainingSession sessionAt10 = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(10, 0));
        TrainingSession sessionAt20 = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(20, 0));
        TrainingSession sessionAt16 = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(16, 0));
        TrainingSession sessionAt8 = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(8, 0));

        timetable.addNewTrainingSession(sessionAt10);
        timetable.addNewTrainingSession(sessionAt20);
        timetable.addNewTrainingSession(sessionAt16);
        timetable.addNewTrainingSession(sessionAt8);

        //Проверить, что занятия идут в порядке от раннего к позднему
        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        Assertions.assertEquals(sessionAt8, mondaySessions.get(0)); //8 утра
        Assertions.assertEquals(sessionAt10, mondaySessions.get(1)); //10 утра
        Assertions.assertEquals(sessionAt16, mondaySessions.get(2)); //4 вечера
        Assertions.assertEquals(sessionAt20, mondaySessions.get(3)); //8 вечера
    }

    @Test //3
    void testEmptyTimetable() {
        Timetable timetable = new Timetable();

        //Проверить, что расписание по дням пусто
        for (DayOfWeek day : DayOfWeek.values()) {
            List<TrainingSession> sessions = timetable.getTrainingSessionsForDay(day);
            Assertions.assertTrue(sessions.isEmpty());
        }

        //Проверить, что расписание по дням и по часам пусто
        for (DayOfWeek day : DayOfWeek.values()) {
            List<TrainingSession> sessions = timetable.getTrainingSessionsForDayAndTime(day, new TimeOfDay(13, 0));
            Assertions.assertTrue(sessions.isEmpty());
        }
    }

    //Тесты для подсчета для тренеров
    @Test //1
    void testgetCountByCoachesSingleCoach() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        timetable.addNewTrainingSession(new TrainingSession(group, coach, DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group, coach, DayOfWeek.MONDAY, new TimeOfDay(15, 0)));

        List<CounterOfTrainings> result = timetable.getCountByCoaches();
        Assertions.assertEquals(1, result.size()); //Проверить, что тренер в списке один
        Assertions.assertEquals(2, result.get(0).getCount()); //Проверить, что у тренера 2 тренировки
    }

    @Test //2
    void testgetCountByCoachesMultipleCoachesSorted() {
        Timetable timetable = new Timetable();

        Group group1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach1 = new Coach("Васильев", "Николай", "Сергеевич");

        Group group2 = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Coach coach2 = new Coach("Васильев", "Сергей", "Николаевич");

        timetable.addNewTrainingSession(new TrainingSession(group1, coach1, DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach1, DayOfWeek.THURSDAY, new TimeOfDay(15, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach1, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(new TrainingSession(group2, coach2, DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach2, DayOfWeek.FRIDAY, new TimeOfDay(15, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2, DayOfWeek.FRIDAY, new TimeOfDay(18, 0)));

        List<CounterOfTrainings> result = timetable.getCountByCoaches();
        Assertions.assertEquals(2, result.size()); //Проверить, что тренеров в списке два

        //Проверить, что тренера сортируются по количеству тренировок в убывание
        Assertions.assertEquals(4, result.get(0).getCount());
        Assertions.assertEquals(3, result.get(1).getCount());
    }

    @Test //3
    void testGetCountByCoachesEmptyTimetable() {
        Timetable timetable = new Timetable();

        //Проверить, что для пустого расписания возвращается пустой список
        List<CounterOfTrainings> result = timetable.getCountByCoaches();
        Assertions.assertTrue(result.isEmpty());
    }
}
