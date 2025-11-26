package com.eazybank.cards.repository;

import com.eazybank.cards.entity.Cards;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface CardsRepository extends JpaRepository<Cards,Long> {

    /**
     * return cards object based on card number
     *
     * @param cardNumber - Card number of the customer
     * @return Optional<Cards>
     */
    Optional<Cards> findByCardNumber(String cardNumber);

    /**
     * return cards object based on mobile number
     *
     * @param mobileNumber - Mobile number of the customer
     * @return Optional<Cards>
     */
    Optional<Cards> findByMobileNumber(String mobileNumber);
}
