package basicSyntax.repository;

import basicSyntax.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {

    /*
    *   Database Sync	- Delayed until transaction commit or an automatic flush.
    *   Performance	- High; allows Hibernate to batch queries and optimize database calls.
    * */
    @Override
    <S extends Order> S save(S entity);

    /*
     *   Database Sync	- Immediate; executes INSERT/UPDATE SQL right away.
     *   Performance - Lower; breaks Hibernate batching optimizations.
     * */
    @Override
    <S extends Order> S saveAndFlush(S entity);
}





