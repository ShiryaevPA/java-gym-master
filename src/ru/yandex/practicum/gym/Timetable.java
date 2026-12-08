package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        this.timetable = new HashMap<>();
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {

        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();

        TreeMap<TimeOfDay, List<TrainingSession>> scheduleOfDay = timetable.get(day);

        if (scheduleOfDay == null) {
            scheduleOfDay = new TreeMap<>();
            timetable.put(day, scheduleOfDay);
        }
        
        List<TrainingSession> sessionsOneTime = scheduleOfDay.get(time);
        
        if (sessionsOneTime == null) {
            sessionsOneTime = new ArrayList<>();
            scheduleOfDay.put(time, sessionsOneTime);
        }
        sessionsOneTime.add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> trainingSessionsForDay = timetable.get(dayOfWeek);

        if (trainingSessionsForDay == null) {
            return null;
        }

        List<TrainingSession> result = new ArrayList<>();
        for (TimeOfDay time : trainingSessionsForDay.navigableKeySet()) { //пришлось спрашивать у ИИ
            result.addAll(trainingSessionsForDay.get(time));              //не понимал для чего подсказка
        }

        return result;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> trainingSessionsForDay = timetable.get(dayOfWeek);

        if (trainingSessionsForDay == null) {
            return null;
        }

        List<TrainingSession> sessionsForTime = trainingSessionsForDay.get(timeOfDay);

        if (sessionsForTime == null) {
            return null;
        }

        return new ArrayList<>(sessionsForTime);
    }
}
