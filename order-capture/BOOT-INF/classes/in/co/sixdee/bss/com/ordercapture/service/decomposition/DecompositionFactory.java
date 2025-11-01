package in.co.sixdee.bss.com.ordercapture.service.decomposition;

import org.springframework.stereotype.Component;

@Component
public class DecompositionFactory {
   protected final OnboardingOrderDecomposition onboardingOrderDecomposition;
   protected final GenericDecomposition genericDecomposition;
   protected final TransferOfServiceDecomposition transferOfServiceDecomposition;
   protected final FourGBIOrderDecomposition fourGBIOrderDecomposition;
   protected final GiftingOrderDecomposition giftingOrderDecomposition;
   protected final PlanUpgradeDowngradeDecomposition planUpgradeDowngradeDecomposition;
   protected final TransferOfServiceBulkDecomposition transferOfServiceBulkDecomposition;

   public OrderDecomposition getDecompositionService(String serviceName) {
      if ("onboardingOrderDecomposition".equalsIgnoreCase(serviceName)) {
         return this.onboardingOrderDecomposition;
      } else if ("genericDecomposition".equals(serviceName)) {
         return this.genericDecomposition;
      } else if ("transferOfServiceDecomposition".equals(serviceName)) {
         return this.transferOfServiceDecomposition;
      } else if ("fourGBIOrderDecomposition".equals(serviceName)) {
         return this.fourGBIOrderDecomposition;
      } else if ("giftingOrderDecomposition".equals(serviceName)) {
         return this.giftingOrderDecomposition;
      } else if ("planUpgradeDowngradeDecomposition".equals(serviceName)) {
         return this.planUpgradeDowngradeDecomposition;
      } else {
         return "transferOfServiceBulkDecomposition".equals(serviceName) ? this.transferOfServiceBulkDecomposition : null;
      }
   }

   public DecompositionFactory(
      final OnboardingOrderDecomposition onboardingOrderDecomposition,
      final GenericDecomposition genericDecomposition,
      final TransferOfServiceDecomposition transferOfServiceDecomposition,
      final FourGBIOrderDecomposition fourGBIOrderDecomposition,
      final GiftingOrderDecomposition giftingOrderDecomposition,
      final PlanUpgradeDowngradeDecomposition planUpgradeDowngradeDecomposition,
      final TransferOfServiceBulkDecomposition transferOfServiceBulkDecomposition
   ) {
      this.onboardingOrderDecomposition = onboardingOrderDecomposition;
      this.genericDecomposition = genericDecomposition;
      this.transferOfServiceDecomposition = transferOfServiceDecomposition;
      this.fourGBIOrderDecomposition = fourGBIOrderDecomposition;
      this.giftingOrderDecomposition = giftingOrderDecomposition;
      this.planUpgradeDowngradeDecomposition = planUpgradeDowngradeDecomposition;
      this.transferOfServiceBulkDecomposition = transferOfServiceBulkDecomposition;
   }
}
