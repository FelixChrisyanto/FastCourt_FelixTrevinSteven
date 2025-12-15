package com.example.fastcourt.model;

import java.util.List;

public class LapanganResponse {
    private boolean success;
    private String message;
    private List<Lapangan> lapangan;

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public List<Lapangan> getLapangan() {
        return lapangan;
    }
}
