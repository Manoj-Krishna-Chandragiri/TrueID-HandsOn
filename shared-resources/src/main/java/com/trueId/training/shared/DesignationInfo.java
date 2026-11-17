package com.trueId.training.shared;

public record DesignationInfo(int id,String title) {
    public DesignationInfo {
        if(id<=0 || title==null || title.isBlank()) throw new IllegalArgumentException("Invalid designation");
        title=title.trim();
    }
}
