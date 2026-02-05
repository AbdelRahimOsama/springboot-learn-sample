package com.example.testapis.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.testapis.model.Account;
import java.util.List;

@Repository
public interface AccountRepo extends JpaRepository<Account,Long> {
    List<Account> findByName(String name);
    List<Account> findByNameContaining(String name);

    //@Query(value = "SELECT * FROM Account WHERE NAME LIKE %:name%",nativeQuery = true) native query
    @Query(value = "select acc from Account acc where acc.name LIKE %:name%")// non native query
    List<Account> search(@Param("name") String name);
}
