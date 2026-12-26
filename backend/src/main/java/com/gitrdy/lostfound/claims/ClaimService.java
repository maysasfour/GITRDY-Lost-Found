package com.gitrdy.lostfound.claims;

import com.gitrdy.lostfound.items.FoundItemReport;
import com.gitrdy.lostfound.users.Admin;
import com.gitrdy.lostfound.users.User;
import java.util.List;

public interface ClaimService {
    Claim submitClaim(User user, FoundItemReport item);
    boolean hasExistingClaim(User user, FoundItemReport item);
    List<Claim> viewClaims(Admin reviewer);
    void reviewClaim(Admin reviewer, Claim claim, ClaimStatus decision);
}
