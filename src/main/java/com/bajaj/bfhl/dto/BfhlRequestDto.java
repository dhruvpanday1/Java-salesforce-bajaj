package com.bajaj.bfhl.dto;

import java.util.List;

public class BfhlRequestDto {
    private List<String> data;

    public BfhlRequestDto() {
    }

    public BfhlRequestDto(List<String> data) {
        this.data = data;
    }

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}
