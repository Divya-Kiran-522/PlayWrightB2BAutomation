package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class Mailinator extends BaseClass {

	public Locator RemoveItemsContinueShopping;
	public Locator RemoveItemsViewCart;
	public Locator NonBBUModalHeader;
	public Locator NonBBUModalStaticText;
	public Locator NonBBUModalProductImage;
	public Locator NonBBUModalProductImage2;
	public Locator CartPageCheckOutMessage;
	public Locator CartPagePromoCodeTitle;
	public Locator CartPagePromoCodeTexBox;
	public Locator CartPageClearCartPopUPButton;
	public Locator CartPagePromoCodeApplyButton;
	public Locator CartPageCheckoutButton;
	public Locator CartPageContinueshoppingLink;
	public Locator CartPageSavecartIcon;
	public Locator CartPageClearcartIcon;
	public Locator CartPageProductPriceTot1;
	public Locator CartPageProductDelIcon1;
	public Locator CartPageProductQTYBox1;
	public Locator CartPageProductName1;
	public Locator CartPageEachProdPrice1;
	public Locator CartPageEachProdSummary1;
	public Locator CartPageGallerImage1;
	public Locator CartPageOrderTotal;

	public Mailinator() {
		RemoveItemsContinueShopping = page.locator("xpath=//button[contains(text(),'Remove Item(s) & Continue Shopping')]");
		RemoveItemsViewCart = page.locator("xpath=//button[contains(text(),'Remove Item(s) & View Cart')]");
		NonBBUModalHeader = page.locator("xpath=//h4[contains(text(),'FOLLOWING ITEMS ARE NOT AVAILABLE IN CALIFORNIA')]");
		NonBBUModalStaticText = page.locator("xpath=//p[contains(text(),'Non-battery backup openers are not available for sale or installation in California on or after July 1, 2019 per SB-969.')]");
		NonBBUModalProductImage = page.locator("xpath=(//p[contains(@class,'p3-dialog__item-name')]//parent::li)[1]");
		NonBBUModalProductImage2 = page.locator("xpath=(//p[contains(@class,'p3-dialog__item-name')]//parent::li)[2]");
		CartPageCheckOutMessage = page.locator(".p3-page-cart__order-details-checkout-message");
		CartPagePromoCodeTitle = page.locator(".p3-page-cart__promo-code-title");
		CartPagePromoCodeTexBox = page.locator("#p3-input__promo-code");
		CartPageClearCartPopUPButton = page.locator("xpath=//button[contains(text(),'Clear Cart')]");
		CartPagePromoCodeApplyButton = page.locator("xpath=//button[contains(@class,'p3-button__primary p3-page-cart__promo-apply-btn')]");
		CartPageCheckoutButton = page.locator("xpath=//button[contains(text(),'Checkout')]");
		CartPageContinueshoppingLink = page.locator("xpath=//a[contains(text(),'Continue shopping')]");
		CartPageSavecartIcon = page.locator("xpath=//button[contains(@data-dialog,'save-cart')]");
		CartPageClearcartIcon = page.locator("xpath=//button[contains(@data-dialog,'clear-cart')]");
		CartPageProductPriceTot1 = page.locator("xpath=(//p[contains(@class,'p3-product__total-price')])[1]");
		CartPageProductDelIcon1 = page.locator("xpath=(//button[contains(@class,'p3-product__button-remove')])[1]");
		CartPageProductQTYBox1 = page.locator("xpath=(//input[contains(@class,'p3-product__quantity-input')])[1]");
		CartPageProductName1 = page.locator("xpath=(//a[contains(@class,'p3-product__name')])[1]");
		CartPageEachProdPrice1 = page.locator("xpath=(//p[contains(@class,'p3-product__price')])[1]");
		CartPageEachProdSummary1 = page.locator("xpath=(//p[contains(@class,'p3-product__description')])[1]");
		CartPageGallerImage1 = page.locator("xpath=(//img[contains(@class,'p3-header__cart-dialog-product-preview-image')])[1]");
		CartPageOrderTotal = page.locator("xpath=//span[contains(text(),'Order Total *')]");
	}
}
