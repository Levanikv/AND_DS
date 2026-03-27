# BottomSheetView

BottomSheetView is a BottomSheetDialogFragment that is stick at bottom of the parent layout (BottomSheetBehavior).

![BottomSheetView](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_bottomsheet_view.png)

## Usage

To add it to your layout,
- Init the BottomSheetView() with the following parameters in the constructor,
- Show the dialog fragment :

```kotlin
    BottomSheetView(
        headerVisibility = Boolean,
        footerVisibility = Boolean,
        titleTextHeader = String,
        body = View,
        buttonTextFooter = String,
        buttonClickListener = Callback,
        shouldDismissAutomatically = Boolean
    ).show(supportFragmentManager, BottomSheetView.TAG)
```

## Parameters

 * headerVisibility : Visibility of the header. Optionnal. Set to True by default
 * footerVisibility : Visibility of the footer. Optionnal. Set to True by default
 * titleTextHeader : Text of the title into the header. Mandatory if header visible
 * body : Inflated view of the body content. Mandatory
 * buttonTextFooter : Text of the button into the footer. Mandatory if header visible
 * buttonClickListener : Listener on the button in footer. Mandatory
 * shouldDismissAutomatically : Possibility of dismissing automatically the dialog after
clicking on the button in the footer. Optionnal. Set to True by default
