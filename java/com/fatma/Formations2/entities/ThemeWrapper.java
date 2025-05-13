package com.fatma.Formations2.entities;

import java.util.List;

public class ThemeWrapper {

    private List<Theme> themes;

    public ThemeWrapper(List<Theme> themes) {
        this.themes = themes;
    }

    public List<Theme> getThemes() {
        return themes;
    }

    public void setThemes(List<Theme> themes) {
        this.themes = themes;
    }
}
