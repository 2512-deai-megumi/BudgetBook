package com.example.householdaccountbook.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.householdaccountbook.dto.CategoryAmount;
import com.example.householdaccountbook.entity.BudgetBook;
import com.example.householdaccountbook.entity.Users;

public interface BudgetBookRepository extends JpaRepository<BudgetBook, Long>{
	//ユーザーごとの家計簿一覧取得
		List<BudgetBook> findByUser(Users user);
		
		Optional<BudgetBook> findByIdAndUser(Long id, Users user);
		
		List<BudgetBook> findByUserAndDateBetweenOrderByDateDesc(Users user, LocalDate startDate, LocalDate endDate);
		
		void deleteByUser(Users user);
		
		//1か月間の支出をカテゴリ別に集計
		
		@Query("SELECT new com.example.householdaccountbook.dto.CategoryAmount(b.category, SUM(b.amount)) " + 
		"FROM BudgetBook b " +
		"WHERE b.user = :user " +
		"AND b.date BETWEEN :startDate AND :endDate " +
		"AND b.type = :type " +
		"GROUP BY b.category " +
		"ORDER BY SUM(b.amount) DESC")
		List<CategoryAmount> findCategorySummary(
				@Param("user") Users user,
				@Param("startDate") LocalDate startDate,
				@Param("endDate") LocalDate endDate,
				@Param("type") String type);
}
