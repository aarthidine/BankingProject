public class MarkService {
    private  final MarkRepository repo;
public MarkService(MarkRepository repo){
    this.repo = repo;
}
public boolean pass(int Studentid){
    return repo.getmark(Studentid) >=50;
}


}
