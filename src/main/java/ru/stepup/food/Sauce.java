package ru.stepup.food;

public class Sauce {


    public enum Sharpness {
        EXPLOSIVE("взрывной"),
        HOT("обжигающий"),
        SOFT("мягкий");

        private final String text;

        Sharpness(String text) {
            this.text = text;
        }

        @Override
        public String toString() {
            return text;
        }
    }

    private final String title;
    private final Sharpness sharpness;

    public Sauce(String title, Sharpness sharpness) {
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (sharpness == null) {
            throw new IllegalArgumentException("Острота должна быть указана");
        }
        this.title = title;
        this.sharpness = sharpness;
    }

    @Override
    public String toString() {
        return "Соус " + title + ": " + sharpness;
    }
}
