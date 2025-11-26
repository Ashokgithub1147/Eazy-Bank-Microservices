package com.eazybank.cards.service.impl;

import com.eazybank.cards.constants.CardsConstants;
import com.eazybank.cards.dto.CardsDto;
import com.eazybank.cards.entity.Cards;
import com.eazybank.cards.exception.CardAlreadyExistsException;
import com.eazybank.cards.exception.ResourceNotFoundException;
import com.eazybank.cards.mapper.CardsMapper;
import com.eazybank.cards.repository.CardsRepository;
import com.eazybank.cards.service.ICardsService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class CardsServiceImpl implements ICardsService {

    private CardsRepository cardsRepository;
    /**
     * create new card
     * @param mobileNumber - Mobile number of the customer
     */
    @Override
    public void createCard(String mobileNumber) {
        Optional<Cards> optionalCard = cardsRepository.findByMobileNumber(mobileNumber);
        if(optionalCard.isPresent()){
            throw new CardAlreadyExistsException("Card already registered with the given mobile number : "+mobileNumber);
        }
        cardsRepository.save(createNewCard(mobileNumber));
    }

    /**
     * create new card object
     * @param mobileNumber
     * @return Cards object
     */
    private Cards createNewCard(String mobileNumber){
        Cards newCard = new Cards();

        newCard.setMobileNumber(mobileNumber);
        Long cardNumber = 100000000000L + new Random().nextInt(900000000);

        newCard.setCardNumber(Long.toString(cardNumber));
        newCard.setCardType(CardsConstants.CREDIT_CARD);
        newCard.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);
        newCard.setAvailableAmount(CardsConstants.NEW_CARD_LIMIT);
        newCard.setAmountUsed(0);
        return newCard;
    }

    /**
     * @param mobileNumber - Mobile number of the customer
     * @return Card Details based on a given mobileNumber
     */
    @Override
    public CardsDto fetchCard(String mobileNumber) {
        Cards card = cardsRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(()-> new ResourceNotFoundException("Card","mobileNumber",mobileNumber));

        return CardsMapper.mapToCardsDto(card,new CardsDto());
    }

    /**
     * @param cardsDto - CardsDto object
     * @return boolean indicating if the update of card details is successful or not
     */
    @Override
    public boolean updateCard(CardsDto cardsDto) {
        boolean isCardUpdated = false;
        Cards card = cardsRepository.findByCardNumber(cardsDto.getCardNumber())
                .orElseThrow(()-> new ResourceNotFoundException("Card","cardNumber",cardsDto.getCardNumber()));
        if(card.getCardNumber()!=null){
            CardsMapper.mapToCard(cardsDto,card);
            cardsRepository.save(card);
            isCardUpdated = true;
        }
        return isCardUpdated;
    }

    /***
     * @param mobileNumber - Mobile number of the customer
     * @return boolean indicating if the delete of card details is successful or not
     */
    @Override
    public boolean delteCard(String mobileNumber) {
        boolean isDeleted = false;
        Cards card = cardsRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(()-> new ResourceNotFoundException("Card","mobileNumber",mobileNumber));
        if(card.getCardNumber()!=null){
            cardsRepository.deleteById(card.getCardId());
            isDeleted = true;
        }
        return isDeleted;
    }
}
