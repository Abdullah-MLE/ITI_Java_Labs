package model;

public record ItemBorrowStats(
    int itemId,
    String title,
    long borrowCount
) {}