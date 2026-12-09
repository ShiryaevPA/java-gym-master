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
            return new ArrayList<>();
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
            return new ArrayList<>();
        }

        List<TrainingSession> sessionsForTime = trainingSessionsForDay.get(timeOfDay);

        if (sessionsForTime == null) {
            return new ArrayList<>();
        }

        return new ArrayList<>(sessionsForTime);
    }

    public List<CounterOfTrainings> getCountByCoaches() {

        Map<Coach, Integer> countsByCoache = new HashMap<>();

        for (TreeMap<TimeOfDay, List<TrainingSession>> scheduleOfDay : timetable.values()) {
            for (List<TrainingSession> sessionsOneTime : scheduleOfDay.values()) {
                for (TrainingSession session : sessionsOneTime) {
                    Coach coach = session.getCoach();
                    countsByCoache.put(coach, countsByCoache.getOrDefault(coach, 0) + 1);
                }
            }
        }

        List<CounterOfTrainings> result = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : countsByCoache.entrySet()) {
            result.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }

        Collections.sort(result);

        return result;
    }
}
