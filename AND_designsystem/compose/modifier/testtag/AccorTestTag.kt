package com.accor.designsystem.compose.modifier.testtag

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import com.accor.designsystem.compose.utils.LocalAccorTestTagPageContext

fun Modifier.accorTestTag(
    type: AccorTestTag.Type,
    component: String,
): Modifier = composed {
    semantics { testTagsAsResourceId = true }
        .testTag(AccorTestTag.new(type = type, component = component).build())
}

/**
 * Nomenclature: feature_pageContext_composant_type
 *
 * Example : convert_payment_addToCart_button
 *   1. Feature: Product scope, keep empty if transverse
 *   2. Page Context: Parent component (usually the screen name)
 *   3. Composant: Component name
 *   4. Type: Component type (button, text, ...)
 */
data class AccorTestTag
@Deprecated(
    "Deprecated",
    ReplaceWith("Use AccorScaffold(testTagPageContext) with AccorTestTag.new(type, component)"),
)
constructor(
    val pageContext: PageContext,
    val type: Type,
    val component: String,
) {

    sealed class PageContext(val value: String)

    object Transverse {
        data object Preview : PageContext("preview")
        data object Pixel : PageContext("pixel")
        data object Debug : PageContext("debug")
        data object BrandLogos : PageContext("brandLogos")
        data object Amenities : PageContext("amenities")
        data object ErrorMissingPageContext : PageContext("errorMissingPageContext")
        data object Gallery : PageContext("gallery")
        data object Breakfasts : PageContext("hotelBreakfasts")
        data object HotelContactActions : PageContext("hotelActions")
        data object HotelDetails : PageContext("hotelDetails")
        data object Html : PageContext("html")
        data object ItemSelection : PageContext("itemSelection")
        data object Main : PageContext("main")
        data object NotificationCenter : PageContext("NotificationCenter")
        data object NotificationCenterOnboarding : PageContext("NotificationCenterOnboarding")
        data object NotificationOnboarding {
            data object NotificationCookieOnboarding : PageContext("notificationCookieOnboarding")
            data object NotificationPermissionsOnboarding : PageContext("notificationPermissionsOnboarding")
        }

        data object OneTrust : PageContext("oneTrust")
        data object PoolsFacility : PageContext("poolsFacility")
        data object SpasFacility : PageContext("spasFacility")
        data object FitnessCentersFacility : PageContext("fitnessCentersFacility")
        data object SplashScreen : PageContext("splashScreen")
        data object StartDispatcher : PageContext("startDispatcher")
        data object Map : PageContext("map")
        data object StreetView : PageContext("streetView")
        data object Parkings : PageContext("MultiParking")
        data object ParkingDetails : PageContext("ParkingDetails")
        data object FloatingSearch : PageContext("floatingSearch")
        data object WebView : PageContext("webView")
        data object PriceDetails : PageContext("PriceDetails")
    }

    object Convert {
        data object AddPaymentCard : PageContext("${FEATURE_CONVERT}_addPaymentCard")
        data object BasketSummary : PageContext("${FEATURE_CONVERT}_basketSummary")
        data object BookingConfirmation : PageContext("${FEATURE_CONVERT}_bookingConfirmation")
        data object BasketSummarySpecificRequest :
            PageContext("${FEATURE_CONVERT}_basketSummarySpecificRequest")

        data object BasketPaymentPaymentMeans :
            PageContext("${FEATURE_CONVERT}_basketPaymentPaymentMeans")

        data object BasketSummaryBasketDetails :
            PageContext("${FEATURE_CONVERT}_basketSummaryBasketDetails")

        data object BasketPaymentTermsAndConditions :
            PageContext("${FEATURE_CONVERT}_basketPaymentTermsAndConditions")

        data object ChangePaymentMethod : PageContext("${FEATURE_CONVERT}_changePaymentMethod")
        data object ExpiringSnuOnboarding : PageContext("${FEATURE_CONVERT}_expiringSnuOnboarding")
        data object HotelDetails : PageContext("${FEATURE_CONVERT}_hotelDetails")
        data object HotelDetailsGallery : PageContext("${FEATURE_CONVERT}_hotelDetailsGallery")
        data object HotelDetailsDescription : PageContext("${FEATURE_CONVERT}_hotelDetailsDescription")
        data object HotelDetailsFlashInfo : PageContext("${FEATURE_CONVERT}_hotelDetailsFlashInfo")
        data object HotelDetailsLabelAmenity : PageContext("${FEATURE_CONVERT}_hotelDetailsLabelAmenity")
        data object HotelDetailsLoyaltyBenefits : PageContext("${FEATURE_CONVERT}_hotelDetailsLoyaltyBenefits")
        data object HotelDetailsReviews : PageContext("${FEATURE_CONVERT}_hotelDetailsReviews")
        data object HotelDetailsRoomOccupancy : PageContext("${FEATURE_CONVERT}_hotelDetailsRoomOccupancy")
        data object LegalNoticeFunnel : PageContext("${FEATURE_CONVERT}_legalNoticeFunnel")
        data object Rooms : PageContext("${FEATURE_CONVERT}_rooms")
        data object RoomDetails : PageContext("${FEATURE_CONVERT}_roomDetails")
        data object Rates : PageContext("${FEATURE_CONVERT}_rates")
        data object RateDetails : PageContext("${FEATURE_CONVERT}_rateDetails")
        data object RatesFilters : PageContext("${FEATURE_CONVERT}_ratesFilters")
        data object ResultFilter : PageContext("${FEATURE_CONVERT}_resultFilter")
        data object ResultList : PageContext("${FEATURE_CONVERT}_resultList")
        data object ResultSorting : PageContext("${FEATURE_CONVERT}_resultSorting")
        data object RateOptions : PageContext("${FEATURE_CONVERT}_rateOptions")
        data object RateOptionDetails : PageContext("${FEATURE_CONVERT}_rateOptionDetails")
        data object RoomOptions : PageContext("${FEATURE_CONVERT}_roomOptions")
        data object MultiroomDuplication : PageContext("${FEATURE_CONVERT}_multiroomDuplication")
        data object FunnelBasket : PageContext("${FEATURE_CONVERT}_funnelBasket")
        data object Payment : PageContext("${FEATURE_CONVERT}_payment")
        data object Wishlists : PageContext("${FEATURE_CONVERT}_wishlists")
        sealed interface SearchSummary {
            data object Main : PageContext("${FEATURE_CONVERT}_searchSummary")
            data object Calendar : PageContext("${FEATURE_CONVERT}_searchSummaryCalendar")
            data object Destination : PageContext("${FEATURE_CONVERT}_searchSummaryDestination")
            data object Guest : PageContext("${FEATURE_CONVERT}_searchSummaryGuest")
            data object Benefits : PageContext("${FEATURE_CONVERT}_searchSummaryBenefits")
            data object Criteria : PageContext("${FEATURE_CONVERT}_searchSummaryCriteria")
        }

        data object EnrollToLoyalty : PageContext("${FEATURE_CONVERT}_enrollToLoyalty")
        data object PriceCalendar : PageContext("${FEATURE_CONVERT}_priceCalendar")
        sealed interface DestinationRestriction {
            data object Dispatcher : PageContext("${FEATURE_CONVERT}_destinationRestrictionDispatcher")
            data object Countries : PageContext("${FEATURE_CONVERT}_destinationRestrictionCountries")
            data object Cities : PageContext("${FEATURE_CONVERT}_destinationRestrictionCities")
            data object Hotels : PageContext("${FEATURE_CONVERT}_destinationRestrictionHotels")
        }

        data object BasketPersonalDetails : PageContext("${FEATURE_CONVERT}_basketPersonalDetails")
        data object PaymentSurchargeConditions : PageContext("${FEATURE_CONVERT}_paymentSurchargeConditions")
    }

    object Engage {
        data object AdvancedParams : PageContext("${FEATURE_ENGAGE}_advancedParams")
        sealed interface Authentication {

            data object Main : PageContext("${FEATURE_ENGAGE}_authentication")
            data object Home : PageContext("${FEATURE_ENGAGE}_authenticationHome")
            data object SignUp : PageContext("${FEATURE_ENGAGE}_authenticationSignUp")
            data object Password : PageContext("${FEATURE_ENGAGE}_authenticationPassword")
            data object PersonalDetails : PageContext("${FEATURE_ENGAGE}_authenticationPersonalDetails")
            data object PersonalDetailsCountrySelection :
                PageContext("${FEATURE_ENGAGE}_authenticationPersonalDetailsGeneralConditionsCountrySelection")

            data object PersonalDetailsStateSelection :
                PageContext("${FEATURE_ENGAGE}_authenticationPersonalDetailsGeneralConditionsStateSelection")

            data object PersonalDetailsGeneralConditions :
                PageContext("${FEATURE_ENGAGE}_authenticationPersonalDetailsGeneralConditions")
        }

        data object AwardDetails : PageContext("${FEATURE_ENGAGE}_awardDetails")

        sealed interface BrandsCorner {
            data object List : PageContext("${FEATURE_ENGAGE}_brandsCorner")
            data object Map : PageContext("${FEATURE_ENGAGE}_brandsCornerMap")
            data object Details : PageContext("${FEATURE_ENGAGE}_brandsCornerBrandDetails")
        }

        data object CardAssistance : PageContext("${FEATURE_ENGAGE}_cardAssistance")
        data object ChangeAppIcon : PageContext("${FEATURE_ENGAGE}_changeAppIcon")
        data object ChangeAppTheme : PageContext("${FEATURE_ENGAGE}_changeAppTheme")
        data object ChangeCurrency : PageContext("${FEATURE_ENGAGE}_changeCurrency")
        data object CreateAccount : PageContext("${FEATURE_ENGAGE}_createAccount")
        data object CreateAccountCheckEligibility : PageContext("${FEATURE_ENGAGE}_createAccountCheckEligibility")
        data object CreateAccountVerifyCode : PageContext("${FEATURE_ENGAGE}_createAccountVerifyCode")
        data object CreateAccountResendCode : PageContext("${FEATURE_ENGAGE}_createAccountResendCode")
        data object CreateAccountChoosePassword : PageContext("${FEATURE_ENGAGE}_createAccountChoosePassword")
        data object CreateAccountCompletePersonalInformations :
            PageContext("${FEATURE_ENGAGE}_createAccountCompletePersonalInformations")

        data object CreateAccountChooseOptions : PageContext("${FEATURE_ENGAGE}_createAccountChooseOptions")
        data object CreateAccountConfirmCreated : PageContext("${FEATURE_ENGAGE}_createAccountConfirmCreated")
        data object CommunicationPreferences : PageContext("${FEATURE_ENGAGE}_communicationPreferences")
        data object CurrentTopBenefits : PageContext("${FEATURE_ENGAGE}_currentTopBenefits")
        data object Dashboard : PageContext("${FEATURE_ENGAGE}_dashboard")
        data object UserPreferences : PageContext("${FEATURE_ENGAGE}_userPreferences")
        data object DealDetails : PageContext("${FEATURE_ENGAGE}_dealDetails")
        data object DealsCorner : PageContext("${FEATURE_ENGAGE}_dealsCorner")
        data object Home : PageContext("${FEATURE_ENGAGE}_home")
        data object CommunicationOptin : PageContext("${FEATURE_ENGAGE}_communicationOptin")
        data object HotelRecommendations : PageContext("${FEATURE_ENGAGE}_hotelrecommendations")
        data object LegalNotice : PageContext("${FEATURE_ENGAGE}_legalNotice")
        data object Login : PageContext("${FEATURE_ENGAGE}_login")
        data object LoginOnboarding : PageContext("${FEATURE_ENGAGE}_loginOnboarding")

        data object Status : PageContext("${FEATURE_ENGAGE}_myStatus")
        data object PreviousBenefits : PageContext("${FEATURE_ENGAGE}_previousBenefits")
        data object TransactionHistory : PageContext("${FEATURE_ENGAGE}_transactionHistory")

        data object Reward : PageContext("${FEATURE_ENGAGE}_reward")
        sealed interface StatusGift {
            data object ChooseEmail : PageContext("${FEATURE_ENGAGE}_statusGiftChooseEmail")
            data object Confirmation : PageContext("${FEATURE_ENGAGE}_statusGiftConfirmation")
        }

        data object LoyaltyCorner : PageContext("${FEATURE_ENGAGE}_loyaltyCorner")
        data object RewardHub : PageContext("${FEATURE_ENGAGE}_rewardHub")

        data object EarnDelay : PageContext("${FEATURE_ENGAGE}_earnDelay")
        data object SavingsDetails : PageContext("${FEATURE_ENGAGE}_savingsDetails")
        data object BurnForGoodOnboarding : PageContext("${FEATURE_ENGAGE}_burnForGoodOnboarding")
        data object SubscriptionCards : PageContext("${FEATURE_ENGAGE}_subscriptionCards")
        data object AutoRetroClaim : PageContext("${FEATURE_ENGAGE}_autoRetroClaim")

        sealed interface Wallet {
            data object Main : PageContext("${FEATURE_ENGAGE}_wallet")
            data object AddCard : PageContext("${FEATURE_ENGAGE}_walletAddCard")
        }

        data object MemberGift : PageContext("${FEATURE_ENGAGE}_memberGift")

        sealed interface AwardVoucher {
            data object Details : PageContext("${FEATURE_ENGAGE}_awardVoucherDetails")
            data object Description : PageContext("${FEATURE_ENGAGE}_awardVoucherDescription")
            data object History : PageContext("${FEATURE_ENGAGE}_awardVoucherHistory")
            data object List : PageContext("${FEATURE_ENGAGE}_awardVoucherList")
            data object Terms : PageContext("${FEATURE_ENGAGE}_awardVoucherTerms")
            data object RedemptionCode : PageContext("${FEATURE_ENGAGE}_awardVoucherRedemptionCode")
        }

        sealed interface StayPlus {
            data object Details : PageContext("${FEATURE_ENGAGE}_stayPlusDetails")
            data object Informations : PageContext("${FEATURE_ENGAGE}_stayPlusInformations")
        }
    }

    object Stay {
        data object ArrivalTime : PageContext("${FEATURE_STAY}_arrivalTime")
        data object ArrivalTimeConfirmation : PageContext("${FEATURE_STAY}_arrivalTimeConfirmation")
        data object Bookings : PageContext("${FEATURE_STAY}_bookings")
        data object AddReservation : PageContext("${FEATURE_STAY}_addReservation")
        data object AddReservationError : PageContext("${FEATURE_STAY}_addReservationError")
        data object AddReservationSuccess : PageContext("${FEATURE_STAY}_addReservationSuccess")
        data object AddReservationHotelSearch : PageContext("${FEATURE_STAY}_addReservationHotelSearch")
        data object History : PageContext("${FEATURE_STAY}_history")
        data object Stay : PageContext("${FEATURE_STAY}_stay")
        data object RoomAccommodation : PageContext("${FEATURE_STAY}_roomAccommodation")
        data object Confirmation : PageContext("${FEATURE_STAY}_confirmation")
        data object HotelCallOptions : PageContext("${FEATURE_STAY}_hotelCallOptions")
        data object CancelReasons : PageContext("${FEATURE_STAY}_cancelReasons")
        data object DrinkVouchers : PageContext("${FEATURE_STAY}_drinkVouchers")
        data object DrinkVouchersFaq : PageContext("${FEATURE_STAY}_drinkVouchersFaq")
        data object DrinkVouchersLegalInformations : PageContext("${FEATURE_STAY}_drinkVouchersLegalInformations")
        data object DrinkVouchersNews : PageContext("${FEATURE_STAY}_drinkVouchersNews")
        data object EarningPointsInformations : PageContext("${FEATURE_STAY}_earningPointsInformations")
        data object Experiences : PageContext("${FEATURE_STAY}_experiences")
        data object CancelConfirmation : PageContext("${FEATURE_STAY}_cancelConfirmation")
        data object ModifyStay : PageContext("${FEATURE_STAY}_modifyAStay")
        data object BarAndRestaurant : PageContext("${FEATURE_STAY}_barAndRestaurant")
        data object Breakfast : PageContext("${FEATURE_STAY}_breakfast")
        data object InAppMessagingUserFeedback : PageContext("${FEATURE_STAY}_inAppMessagingUserFeedback")
    }

    enum class Type(val value: String) {
        Advisory("advisory"),
        Alert("alert"),
        Badge("badge"), // Badge, Chip
        BottomBar("bottombar"),
        Button("button"),
        Card("card"),
        Carousel("carousel"),
        Casino("casino"),
        Checkbox("checkbox"), // Checkbox, RadioButton
        DropDownMenu("dropDownMenu"),
        Image("image"), // Image, Icon, Lottie
        Informative("informative"),
        Input("input"), // TextField
        ListItem("listItem"), // ListItem, ListLabel
        Loader("loader"),
        Map("map"),
        Metadata("metadata"),
        Picker("picker"), // Dropdown
        SlidingButton("slidingButton"),
        Snackbar("snackbar"),
        Stepper("stepper"),
        Slider("slider"),
        Surface("surface"),
        Switch("switch"),
        TabItem("tabItem"),
        Text("text"),
        TopBar("topbar"),
        View("view"), // Group of views
        WebView("webview"),
    }

    companion object {

        private const val FEATURE_CONVERT = "convert"
        private const val FEATURE_ENGAGE = "engage"
        private const val FEATURE_STAY = "stay"

        @Deprecated("Use instead Modifier.accorTestTag()")
        @Composable
        fun new(
            type: Type,
            component: String,
        ): AccorTestTag = LocalAccorTestTagPageContext.current?.let {
            AccorTestTag(
                pageContext = it,
                type = type,
                component = component,
            )
        } ?: AccorTestTag(
            pageContext = Transverse.ErrorMissingPageContext,
            type = type,
            component = component,
        )

        fun preview(): AccorTestTag {
            return AccorTestTag(Transverse.Preview, Type.View, "component")
        }
    }
}

fun AccorTestTag.build(): String {
    return "${pageContext.value}_${component}_${type.value}"
}
