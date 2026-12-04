import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        // Use PremiumTopping subclasses here

        // Parent class for Meat and Cheese
    }

    private abstract static class PremiumTopping {
        private final BigDecimal BigDecimal;
        private boolean isExtraPortion;
        private BigDecimal extraPortionPrice;

        public PremiumTopping(boolean isExtra) {
            BigDecimal= BigDecimal; 
            this.extraPortionPrice = BigDecimal;
        }
        public void setExtraPortion(boolean isExtraPortion);
            this.isExtraPortion=

        public boolean isExtraPortion() {
            return isExtraPortion;
        }
        public BigDecimal getExtraPortionPrice() {
            return extraPortionPrice;
        }

        public abstract BigDecimal getPrice(int size);

        public BigDecimal calculatePrice(int size) {
            BigDecimal basePrice = getPrice(size);
            if (isExtraPortion && extraPortionPrice != null) {
                return basePrice.add(extraPortionPrice);
            }
            return basePrice;
        }
    }
}


    }
}