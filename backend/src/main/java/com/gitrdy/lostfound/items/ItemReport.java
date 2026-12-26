package com.gitrdy.lostfound.items;

import com.gitrdy.lostfound.users.User;

public abstract sealed class ItemReport permits LostItemReport, FoundItemReport {
    public final long reportId;
    public final User submittedBy;
    public final String itemName;
    public final String description;
    public final String category;

    protected ItemReport(long reportId, User submittedBy, String itemName,
                         String description, String category) {
        this.reportId = reportId;
        this.submittedBy = submittedBy;
        this.itemName = itemName;
        this.description = description;
        this.category = category;
    }

    public abstract String getReportType();
}
