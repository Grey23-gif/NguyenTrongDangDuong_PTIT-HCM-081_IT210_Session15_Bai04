@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public int applyDiscountByCategory(String category, Double discountPercentage) {

        if (discountPercentage == null || discountPercentage < 0 || discountPercentage > 100) {
            throw new InvalidDiscountException(
                    "Phần trăm giảm giá không hợp lệ. Giá trị phải từ 0 đến 100."
            );
        }

        if (category == null || category.trim().isEmpty()) {
            throw new ProductNotFoundException(
                    "Danh mục không được để trống."
            );
        }

        int updatedRows = productRepository.updatePriceByCategoryAndActiveStatus(
                category,
                discountPercentage
        );

        if (updatedRows == 0) {
            throw new ProductNotFoundException(
                    "Không tìm thấy sản phẩm nào để cập nhật."
            );
        }

        return updatedRows;
    }
}