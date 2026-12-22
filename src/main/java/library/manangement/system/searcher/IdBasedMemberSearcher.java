package library.manangement.system.searcher;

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
