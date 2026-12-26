package com.gitrdy.lostfound.claims;

import com.gitrdy.lostfound.items.FoundItemReport;
import com.gitrdy.lostfound.users.User;
import java.time.Instant;

public record Claim(long claimId, User claimant, FoundItemReport item,
                    ClaimStatus status, Instant createdAt) {}
