package library.manangement.system.searcher;

import library.manangement.system.user.Member;

import java.util.List;

public class IdBasedMemberSearcher implements MemberSearcher {
    private int memberId;

    public IdBasedMemberSearcher(int memberId) {
        this.memberId = memberId;
    }

    @Override
    public List<Member> search() {
        return null;
    }
}
