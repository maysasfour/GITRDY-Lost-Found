package com.gitrdy.lostfound.items;

import com.gitrdy.lostfound.users.User;
import java.time.LocalDate;

public final class LostItemReport extends ItemReport {
    public final String lastSeenLocation;
    public final LocalDate dateLost;

    public LostItemReport(long reportId, User submittedBy, String itemName,
                           String description, String category, String lastSeenLocation,
                           LocalDate dateLost) {
        super(reportId, submittedBy, itemName, description, category);
        this.lastSeenLocation = lastSeenLocation;
        this.dateLost = dateLost;
    }

    @Override
    public String getReportType() {
        return "lost";
    }
}
