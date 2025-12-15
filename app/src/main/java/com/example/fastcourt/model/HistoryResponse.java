package com.example.fastcourt.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class HistoryResponse {

    @SerializedName("success")
    private boolean success;

    @SerializedName("data")
    private List<Reservasi> data;

    public boolean isSuccess() {
        return success;
    }

    public List<Reservasi> getData() {
        return data;
    }
}
