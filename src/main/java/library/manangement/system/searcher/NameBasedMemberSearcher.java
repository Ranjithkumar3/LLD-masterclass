package library.manangement.system.searcher;

import library.manangement.system.user.Member;

import java.util.List;

public class NameBasedMemberSearcher implements MemberSearcher {
    private String memberName;

    public NameBasedMemberSearcher(String memberName) {
        this.memberName = memberName;
    }

    @Override
    public List<Member> search() {
        return null;
    }
}
