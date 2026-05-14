public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
        UPDATE Product p
        SET p.price = p.price - (p.price * :discountPercentage / 100)
        WHERE p.category = :category
        AND p.status = 'ACTIVE'
    """)
    int updatePriceByCategoryAndActiveStatus(
            @Param("category") String category,
            @Param("discountPercentage") Double discountPercentage
    );
}