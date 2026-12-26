package com.gitrdy.lostfound.items;

import com.gitrdy.lostfound.users.User;
import java.time.LocalDate;

public final class FoundItemReport extends ItemReport {
    public final String foundLocation;
    public final LocalDate dateFound;
    public final FoundItemStatus status;

    public FoundItemReport(long reportId, User submittedBy, String itemName,
                           String description, String category, String foundLocation,
                           LocalDate dateFound, FoundItemStatus status) {
        super(reportId, submittedBy, itemName, description, category);
        this.foundLocation = foundLocation;
        this.dateFound = dateFound;
        this.status = status;
    }

    @Override
    public String getReportType() {
        return "found";
    }
}
