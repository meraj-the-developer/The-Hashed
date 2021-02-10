package com.ecommerce.theHashed.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.theHashed.model.CustomerCard;

@Repository
public interface CustomerCardRepository extends JpaRepository<CustomerCard, String> {

	List<CustomerCard> findByCustomerAccount_Id(String userId);

	@Transactional
	void deleteByIdAndCustomerAccount_Id(String customerAddressId, String userId);

	Optional<CustomerCard> findByCardNo(Long cardNo);

}
